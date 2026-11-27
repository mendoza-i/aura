package app.aura.prtracker;

import android.app.Activity;
import android.app.PictureInPictureParams;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Rational;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/**
 * Aura for Android: a full-screen WebView that runs the Aura web app bundled in assets/index.html.
 * Workouts are saved on the phone (WebView localStorage), so the app works offline.
 */
public class MainActivity extends Activity {

    private static final int PICK_PHOTO = 7;
    private WebView web;
    private ValueCallback<Uri[]> pendingPhoto;
    /** False until the web app has loaded. Until then the black startup screen with the crown stays up. */
    private boolean ready = false;
    /** True during a workout: leaving the app shrinks Aura into a floating window instead of hiding it. */
    private boolean autoPip = false;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        web = new WebView(this);
        web.setBackgroundColor(0xFF0D0D0D);
        setContentView(web);

        // Keep the startup screen (crown on black) up until Aura has loaded, so it never flashes an empty frame.
        // Aura then picks up the same crown in the same spot and animates it away.
        final View content = findViewById(android.R.id.content);
        content.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() {
            @Override
            public boolean onPreDraw() {
                if (!ready) return false;
                content.getViewTreeObserver().removeOnPreDrawListener(this);
                return true;
            }
        });
        content.postDelayed(this::markReady, 2500); // safety net: never hold the splash longer than this

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);          // localStorage: where every workout is saved
        s.setAllowFileAccess(true);
        s.setMediaPlaybackRequiresUserGesture(false); // rest-timer beep
        s.setTextZoom(100);                    // keep the layout as designed even with large system fonts

        web.addJavascriptInterface(new Bridge(), "AuraNative");

        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                String scheme = uri.getScheme();
                if ("http".equals(scheme) || "https".equals(scheme)) {
                    // Links like the privacy policy open in the phone's browser.
                    try { startActivity(new Intent(Intent.ACTION_VIEW, uri)); } catch (Exception ignored) { }
                    return true;
                }
                return false;
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                markReady();
            }
        });

        web.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> callback, FileChooserParams params) {
                // Profile photo picker.
                if (pendingPhoto != null) pendingPhoto.onReceiveValue(null);
                pendingPhoto = callback;
                Intent pick = new Intent(Intent.ACTION_GET_CONTENT);
                pick.addCategory(Intent.CATEGORY_OPENABLE);
                pick.setType("image/*");
                try {
                    startActivityForResult(Intent.createChooser(pick, "Choose a photo"), PICK_PHOTO);
                } catch (Exception e) {
                    pendingPhoto = null;
                    return false;
                }
                return true;
            }
        });

        if (state != null) web.restoreState(state);
        else web.loadUrl("file:///android_asset/index.html");
    }

    private void markReady() {
        if (ready) return;
        ready = true;
        getWindow().setBackgroundDrawable(new ColorDrawable(0xFF0D0D0D));
        View content = findViewById(android.R.id.content);
        if (content != null) content.invalidate();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != PICK_PHOTO || pendingPhoto == null) return;
        Uri[] result = null;
        if (resultCode == RESULT_OK && data != null && data.getData() != null) result = new Uri[]{ data.getData() };
        pendingPhoto.onReceiveValue(result);
        pendingPhoto = null;
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        web.saveState(out);
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() {
        // Let Aura close a sheet or go back a screen first; leave the app only from Today.
        web.evaluateJavascript("(window.auraBack && window.auraBack()) ? 'yes' : 'no'", value -> {
            if (!"\"yes\"".equals(value)) MainActivity.super.onBackPressed();
        });
    }

    /** Shrink Aura into Android's floating picture-in-picture window (Android 8+). */
    private void enterPip() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return;
        try {
            enterPictureInPictureMode(new PictureInPictureParams.Builder().setAspectRatio(new Rational(3, 4)).build());
        } catch (Exception ignored) { }
    }

    @Override
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        if (autoPip) enterPip(); // pressed Home mid-workout: keep the timer floating on screen
    }

    @Override
    public void onPictureInPictureModeChanged(boolean inPip, Configuration config) {
        super.onPictureInPictureModeChanged(inPip, config);
        web.evaluateJavascript("window.auraPip && window.auraPip(" + inPip + ")", null);
    }

    @Override
    protected void onPause() {
        super.onPause();
        // In the floating window the app is "paused" but still on screen: keep the timer running.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N && isInPictureInPictureMode()) return;
        web.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        web.onResume();
    }

    /** Small set of phone features the web app can call as window.AuraNative. */
    private class Bridge {
        @JavascriptInterface
        public void keepAwake(boolean on) {
            runOnUiThread(() -> {
                if (on) getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                else getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            });
        }

        /** Opens the floating window. Returns false on phones older than Android 8. */
        @JavascriptInterface
        public boolean pip() {
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return false;
            runOnUiThread(MainActivity.this::enterPip);
            return true;
        }

        @JavascriptInterface
        public void autoPip(boolean on) {
            autoPip = on;
        }

        @JavascriptInterface
        public void copy(String text) {
            runOnUiThread(() -> {
                ClipboardManager cm = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                if (cm != null) cm.setPrimaryClip(ClipData.newPlainText("Aura workout", text));
            });
        }
    }
}

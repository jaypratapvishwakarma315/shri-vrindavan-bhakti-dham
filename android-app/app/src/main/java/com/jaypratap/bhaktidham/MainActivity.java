package com.jaypratap.bhaktidham;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private WebView webView;
    private static final String HOME =
        "https://shri-vrindavan-bhakti-dham.web.app";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showSplash();
        new Handler().postDelayed(this::openWebsite, 2200);
    }

    private void showSplash() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(24, 24, 24, 24);

        GradientDrawable bg = new GradientDrawable(
            GradientDrawable.Orientation.TOP_BOTTOM,
            new int[]{0xFFFFF4D6, 0xFFE9C77D, 0xFFFFEBC2}
        );
        layout.setBackground(bg);

        ImageView logo = new ImageView(this);
        logo.setImageResource(R.mipmap.ic_launcher);
        logo.setScaleType(ImageView.ScaleType.FIT_CENTER);
        layout.addView(logo, new LinearLayout.LayoutParams(dp(190), dp(190)));

        TextView title = new TextView(this);
        title.setText("श्री वृंदावन भक्ति धाम");
        title.setTextColor(0xFF713B12);
        title.setTextSize(25);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 25, 0, 10);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("भक्ति, नाम-जाप और सद्विचार");
        subtitle.setTextColor(0xFF80552A);
        subtitle.setTextSize(16);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        TextView radhe = new TextView(this);
        radhe.setText("॥ राधे राधे ॥ 🙏");
        radhe.setTextColor(0xFF9B4B18);
        radhe.setTextSize(21);
        radhe.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        radhe.setGravity(Gravity.CENTER);
        radhe.setPadding(0, 35, 0, 0);
        layout.addView(radhe);

        setContentView(layout);
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private void openWebsite() {
        webView = new WebView(this);
        setContentView(webView);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);

        CookieManager cookies = CookieManager.getInstance();
        cookies.setAcceptCookie(true);
        cookies.setAcceptThirdPartyCookies(webView, true);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(
                WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                String host = uri.getHost();

                if (host != null &&
                    (host.equals("shri-vrindavan-bhakti-dham.web.app") ||
                     host.endsWith(".googleapis.com") ||
                     host.endsWith(".firebaseapp.com"))) {
                    return false;
                }

                if ("https".equals(uri.getScheme())) {
                    startActivity(new Intent(Intent.ACTION_VIEW, uri));
                    return true;
                }
                return true;
            }
        });

        webView.setWebChromeClient(new WebChromeClient());
        webView.loadUrl(HOME);
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}

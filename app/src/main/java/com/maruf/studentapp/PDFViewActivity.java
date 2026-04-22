package com.maruf.studentapp;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.app.AlertDialog;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.airbnb.lottie.LottieAnimationView;
import com.github.barteksc.pdfviewer.PDFView;

import java.io.InputStream;
import java.net.URL;

public class PDFViewActivity extends AppCompatActivity {
    WebView pdfView;
    LottieAnimationView animationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pdf_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        animationView = findViewById(R.id.animationView);
        pdfView = findViewById(R.id.webView);

        // প্রথমে animationView দেখাও
        animationView.setVisibility(VISIBLE);

        String pdfUrl = getIntent().getStringExtra("pdf_url");

        pdfView.getSettings().setJavaScriptEnabled(true);

        // WebViewClient দিয়ে পেজ লোড স্ট্যাটাস ট্র্যাক করা
        pdfView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageStarted(WebView view, String url, android.graphics.Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                // লোড শুরু হলে animationView দেখাও
                animationView.setVisibility(VISIBLE);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                // লোড শেষ হলে animationView লুকাও
                animationView.setVisibility(GONE);
            }
        });

        // Google Docs দিয়ে PDF লোড করা
        pdfView.loadUrl("https://docs.google.com/gview?embedded=true&url=" + pdfUrl);


    }
}
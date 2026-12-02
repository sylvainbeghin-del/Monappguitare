package com.example.swfapp;

import android.os.Bundle;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        WebView myWebView = new WebView(this);
        setContentView(myWebView);
        
        WebSettings webSettings = myWebView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setAllowFileAccess(true);
        webSettings.setAllowContentAccess(true);
        myWebView.setWebViewClient(new WebViewClient());
        
        // Charge le lecteur Ruffle (qui lit le flash) et lui indique de lire votre fichier SWF
        myWebView.loadDataWithBaseURL("file:///android_asset/", 
            "<html><head><style>body{margin:0;padding:0;background-color:black;}</style></head>" +
            "<body><embed src='file:///android_asset/harmonie.swf' width='100%' height='100%' type='application/x-shockwave-flash'></body></html>", 
            "text/html", "UTF-8", null);
    }
}

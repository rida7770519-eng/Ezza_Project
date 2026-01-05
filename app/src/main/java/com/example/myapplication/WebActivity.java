package com.example.myapplication;

import android.os.Bundle;
import android.webkit.WebView;

public class WebActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_web);

        WebView web = findViewById(R.id.webView);
        web.getSettings().setJavaScriptEnabled(true);
        web.loadUrl("https://jsonplaceholder.typicode.com");
    }
}


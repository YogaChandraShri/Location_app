package com.example.a23ucs136;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Googlemap extends AppCompatActivity {
    String lat,lon;
    Intent i;
    WebView wb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_googlemap);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    wb=(WebView) findViewById(R.id.googlemap);
    Bundle b=new Bundle();
    b=getIntent().getExtras();
    lat=b.getString("keylat");
    lon=b.getString("keylon");
    WebSettings ws=wb.getSettings();
    ws.setJavaScriptEnabled(true);
    wb.loadUrl("https://www.google.com/maps/@"+lat+","+lon+",16.08z");
    wb.setWebViewClient(new WebViewClient());

    }
}
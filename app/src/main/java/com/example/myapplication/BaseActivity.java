package com.example.myapplication;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // Load dark/light preference
        SharedPreferences prefs = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        boolean dark = prefs.getBoolean("dark_theme", false);

        // Apply theme
        if (dark)
            setTheme(R.style.Theme_MyApplication_Dark);
        else
            setTheme(R.style.Theme_MyApplication_Light);

        super.onCreate(savedInstanceState);
    }
}




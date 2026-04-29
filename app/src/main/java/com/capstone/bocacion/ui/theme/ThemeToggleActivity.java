package com.capstone.bocacion.ui.theme;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.capstone.bocacion.R;
import com.google.android.material.button.MaterialButton;

public class ThemeToggleActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "theme_prefs";
    private static final String KEY_NIGHT_MODE = "night_mode";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applySavedTheme();
        setContentView(R.layout.activity_main);

        MaterialButton btnToggleTheme = findViewById(R.id.btnToggleTheme);
        btnToggleTheme.setOnClickListener(v -> toggleTheme());
    }

    private void applySavedTheme() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        boolean nightMode = prefs.getBoolean(KEY_NIGHT_MODE, false);
        AppCompatDelegate.setDefaultNightMode(nightMode ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
    }

    private void toggleTheme() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        boolean nightMode = prefs.getBoolean(KEY_NIGHT_MODE, false);
        boolean newMode = !nightMode;

        prefs.edit().putBoolean(KEY_NIGHT_MODE, newMode).apply();
        AppCompatDelegate.setDefaultNightMode(newMode ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
        Toast.makeText(this, newMode ? getString(R.string.theme_status_dark) : getString(R.string.theme_status_light), Toast.LENGTH_SHORT).show();
    }
}

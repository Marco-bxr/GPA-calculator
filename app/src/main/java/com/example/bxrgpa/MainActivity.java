package com.example.bxrgpa;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY = 18000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Delay for 4 seconds before moving to second activity
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(MainActivity.this, second.class);
            startActivity(intent);
            finish(); // close splash so user can't return with back button
        }, SPLASH_DELAY);
    }
}

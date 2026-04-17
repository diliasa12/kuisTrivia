package com.example.kuis;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class TentangActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tentang);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_tentang_container, new TentangFragment())
                .commit();
    }
}
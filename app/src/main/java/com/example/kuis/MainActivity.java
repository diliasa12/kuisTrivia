package com.example.kuis;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    private Button btnMulai, btnTentang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnMulai = findViewById(R.id.btn_mulai);
        btnTentang = findViewById(R.id.btn_tentang);

        btnMulai.setOnClickListener(this);
        btnTentang.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_mulai) {
            startActivity(new Intent(this, KuisActivity.class));
        } else if (v.getId() == R.id.btn_tentang) {
            startActivity(new Intent(this, TentangActivity.class));
        }
    }
}
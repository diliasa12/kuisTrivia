package com.example.kuis;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HasilActivity extends AppCompatActivity implements View.OnClickListener {
    private Button btnUlangi, btnKembali;
    private TextView tvSkor, tvKeterangan, tvEmoji;
    private int skor, total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hasil);

        skor = getIntent().getIntExtra("SKOR", 0);
        total = getIntent().getIntExtra("TOTAL", 5);

        tvSkor = findViewById(R.id.tv_skor);
        tvKeterangan = findViewById(R.id.tv_keterangan);
        tvEmoji = findViewById(R.id.tv_emoji);
        btnUlangi = findViewById(R.id.btn_ulangi);
        btnKembali = findViewById(R.id.btn_kembali);

        tvSkor.setText(skor + " / " + total);

        // Keterangan berdasarkan skor
        if (skor == total) {
            tvEmoji.setText("🏆");
            tvKeterangan.setText("Sempurna! Kamu luar biasa!");
        } else if (skor >= total / 2) {
            tvEmoji.setText("👍");
            tvKeterangan.setText("Bagus! Terus tingkatkan!");
        } else {
            tvEmoji.setText("😅");
            tvKeterangan.setText("Jangan menyerah, coba lagi!");
        }

        btnUlangi.setOnClickListener(this);
        btnKembali.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_ulangi) {
            startActivity(new Intent(this, KuisActivity.class));
            finish();
        } else if (v.getId() == R.id.btn_kembali) {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        }
    }
}
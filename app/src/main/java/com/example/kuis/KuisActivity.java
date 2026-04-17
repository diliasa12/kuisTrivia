package com.example.kuis;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class KuisActivity extends AppCompatActivity {

    private Soal[] daftarSoal;
    private int skorAkhir = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kuis);

        // Inisialisasi soal
        daftarSoal = new Soal[]{
                new Soal("Ibukota Indonesia adalah?",
                        new String[]{"Bandung", "Surabaya", "Jakarta", "Medan"}, 2),
                new Soal("Berapa hasil dari 7 x 8?",
                        new String[]{"54", "56", "58", "60"}, 1),
                new Soal("Planet terbesar di tata surya adalah?",
                        new String[]{"Saturnus", "Mars", "Bumi", "Jupiter"}, 3),
                new Soal("Siapa penemu telepon?",
                        new String[]{"Thomas Edison", "Alexander Graham Bell", "Nikola Tesla", "Isaac Newton"}, 1),
                new Soal("Bahasa pemrograman Android yang resmi dari Google adalah?",
                        new String[]{"Java", "Python", "Kotlin", "C++"}, 2)
        };

        // Tampilkan soal pertama
        tampilkanSoal(0, 0);
    }

    public void tampilkanSoal(int nomorSoal, int skor) {
        this.skorAkhir = skor;
        SoalFragment fragment = SoalFragment.newInstance(nomorSoal, skor, daftarSoal);
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    public void selesaiKuis(int skorFinal) {
        Intent intent = new Intent(this, HasilActivity.class);
        intent.putExtra("SKOR", skorFinal);
        intent.putExtra("TOTAL", daftarSoal.length);
        startActivity(intent);
        finish();
    }
}
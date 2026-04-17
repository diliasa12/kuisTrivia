package com.example.kuis;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class SoalFragment extends Fragment implements View.OnClickListener {

    private int nomorSoal;
    private int skor;
    private Soal[] daftarSoal;

    public static SoalFragment newInstance(int nomorSoal, int skor, Soal[] daftarSoal) {
        SoalFragment fragment = new SoalFragment();
        fragment.nomorSoal = nomorSoal;
        fragment.skor = skor;
        fragment.daftarSoal = daftarSoal;
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_soal, container, false);

        TextView tvProgress = view.findViewById(R.id.tv_progress);
        ProgressBar progressBar = view.findViewById(R.id.progress_bar);
        TextView tvPertanyaan = view.findViewById(R.id.tv_pertanyaan);
        Button btnA = view.findViewById(R.id.btn_a);
        Button btnB = view.findViewById(R.id.btn_b);
        Button btnC = view.findViewById(R.id.btn_c);
        Button btnD = view.findViewById(R.id.btn_d);

        Soal soal = daftarSoal[nomorSoal];

        tvProgress.setText("Soal " + (nomorSoal + 1) + " dari " + daftarSoal.length);
        progressBar.setProgress(nomorSoal + 1);
        tvPertanyaan.setText(soal.getPertanyaan());

        btnA.setText(soal.getPilihan()[0]);
        btnB.setText(soal.getPilihan()[1]);
        btnC.setText(soal.getPilihan()[2]);
        btnD.setText(soal.getPilihan()[3]);

        btnA.setOnClickListener(this);
        btnB.setOnClickListener(this);
        btnC.setOnClickListener(this);
        btnD.setOnClickListener(this);

        // Warna teks hitam agar terbaca di background terang
        btnA.setTextColor(0xFF000000);
        btnB.setTextColor(0xFF000000);
        btnC.setTextColor(0xFF000000);
        btnD.setTextColor(0xFF000000);

        return view;
    }

    @Override
    public void onClick(View v) {
        Soal soal = daftarSoal[nomorSoal];
        int jawaban = -1;

        if (v.getId() == R.id.btn_a) jawaban = 0;
        else if (v.getId() == R.id.btn_b) jawaban = 1;
        else if (v.getId() == R.id.btn_c) jawaban = 2;
        else if (v.getId() == R.id.btn_d) jawaban = 3;

        int skorBaru = skor;
        if (jawaban == soal.getJawabanBenar()) {
            skorBaru++;
        }

        KuisActivity activity = (KuisActivity) getActivity();
        if (activity != null) {
            int soalBerikutnya = nomorSoal + 1;
            if (soalBerikutnya < daftarSoal.length) {
                activity.tampilkanSoal(soalBerikutnya, skorBaru);
            } else {
                activity.selesaiKuis(skorBaru);
            }
        }
    }
}
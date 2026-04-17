package com.example.kuis;

public class Soal {
    private String pertanyaan;
    private String[] pilihan;
    private int jawabanBenar; // index 0-3

    public Soal(String pertanyaan, String[] pilihan, int jawabanBenar) {
        this.pertanyaan = pertanyaan;
        this.pilihan = pilihan;
        this.jawabanBenar = jawabanBenar;
    }

    public String getPertanyaan() { return pertanyaan; }
    public String[] getPilihan() { return pilihan; }
    public int getJawabanBenar() { return jawabanBenar; }
}
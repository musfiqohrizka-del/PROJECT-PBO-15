package model;

import java.awt.Color;

public class SampahAnorganik extends Sampah {
    public SampahAnorganik(int id, String nama, String penjelasan, int level) {
        super(id, nama, penjelasan, level);
    }
    @Override public String getKategori() { return "ANORGANIK"; }
    @Override public Color getWarna() { return new Color(25, 118, 210); }
    @Override public String getDeskripsiKategori() {
        return "Sampah yang sulit terurai dan umumnya bisa didaur ulang (plastik, kaca, logam, kertas).";
    }
}

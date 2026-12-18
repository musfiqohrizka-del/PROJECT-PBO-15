package model;

import java.awt.Color;

public class SampahB3 extends Sampah {
    public SampahB3(int id, String nama, String penjelasan, int level) {
        super(id, nama, penjelasan, level);
    }
    @Override public String getKategori() { return "B3"; }
    @Override public Color getWarna() { return new Color(198, 40, 40); }
    @Override public String getDeskripsiKategori() {
        return "Bahan Berbahaya dan Beracun: baterai, lampu neon, obat kedaluwarsa, pestisida, dll.";
    }
}

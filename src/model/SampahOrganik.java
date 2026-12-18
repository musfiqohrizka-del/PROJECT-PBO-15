package model;

import java.awt.Color;

public class SampahOrganik extends Sampah {
    public SampahOrganik(int id, String nama, String penjelasan, int level) {
        super(id, nama, penjelasan, level);
    }
    @Override public String getKategori() { return "ORGANIK"; }
    @Override public Color getWarna() { return new Color(46, 125, 50); }
    @Override public String getDeskripsiKategori() {
        return "Sampah yang berasal dari makhluk hidup dan mudah terurai (sisa makanan, daun, dll).";
    }
}

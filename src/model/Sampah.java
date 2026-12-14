package model;

import java.awt.Color;

public abstract class Sampah {
    protected int id;
    protected String nama;
    protected String penjelasan;
    protected int level;
    protected String gambar; 

    public Sampah(int id, String nama, String penjelasan, int level) {
        this.id = id;
        this.nama = nama;
        this.penjelasan = penjelasan;
        this.level = level;
    }

    public abstract String getKategori();
    public abstract Color getWarna();
    public abstract String getDeskripsiKategori();

    public boolean cekJawaban(String kategoriDipilih) {
        return getKategori().equalsIgnoreCase(kategoriDipilih);
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getPenjelasan() { return penjelasan; }
    public int getLevel() { return level; }
    public String getGambar() { return gambar; }                      
    public void setGambar(String gambar) { this.gambar = gambar; }    
}

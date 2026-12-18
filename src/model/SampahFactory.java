package model;

public class SampahFactory {
    public static Sampah buat(int id, String nama, String kategori, String penjelasan, int level) {
        switch (kategori.toUpperCase()) {
            case "ORGANIK":   return new SampahOrganik(id, nama, penjelasan, level);
            case "ANORGANIK": return new SampahAnorganik(id, nama, penjelasan, level);
            case "B3":        return new SampahB3(id, nama, penjelasan, level);
            default: throw new IllegalArgumentException("Kategori tidak dikenal: " + kategori);
        }
    }
    public static Sampah buat(int id, String nama, String kategori, String penjelasan, int level, String gambar) {
        Sampah s = buat(id, nama, kategori, penjelasan, level);
        s.setGambar(gambar);
        return s;
    }
}

package model;

public class LevelConfig {
    public static final int JUMLAH_LEVEL = 10;
    public static final int PERSEN_LULUS = 60;   

    private static final int[] SOAL  = {0, 5, 5, 6, 6, 7, 7, 8, 8, 9, 20};
    private static final int[] WAKTU = {0, 60, 55, 55, 50, 50, 45, 45, 40, 40, 90};

    public static int jumlahSoal(int level) { return SOAL[level]; }
    public static int waktu(int level) { return WAKTU[level]; }

    public static int tingkat(int level) {
        if (level >= 10) return 0;
        return (level - 1) / 3 + 1;
    }

    public static String namaTingkat(int level) {
        switch (tingkat(level)) {
            case 1: return "Mudah";
            case 2: return "Sedang";
            case 3: return "Sulit";
            default: return "Gabungan";
        }
    }

    public static int minimalBenar(int level) {
        return (int) Math.ceil(jumlahSoal(level) * PERSEN_LULUS / 100.0);
    }
}

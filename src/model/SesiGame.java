package model;

/** Implementasi interface DapatDinilai untuk satu sesi permainan. */
public class SesiGame implements DapatDinilai {
    private int skor, benar, salah;

    @Override
    public int hitungPoin(boolean benar) {
        return benar ? POIN_BENAR : POIN_SALAH;
    }

    @Override
    public void tambahJawaban(boolean b) {
        skor += hitungPoin(b);
        if (b) benar++; else salah++;
    }

    @Override public int getSkor() { return skor; }
    @Override public int getJumlahBenar() { return benar; }
    @Override public int getJumlahSalah() { return salah; }
}

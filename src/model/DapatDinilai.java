package model;

public interface DapatDinilai {
    int POIN_BENAR = 10;
    int POIN_SALAH = 0;

    int hitungPoin(boolean benar);
    void tambahJawaban(boolean benar);
    int getSkor();
    int getJumlahBenar();
    int getJumlahSalah();
}

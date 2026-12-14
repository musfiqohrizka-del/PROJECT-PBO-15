package model;

import db.SampahDAO;
import gui.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.*;

public class Pemain extends Pengguna {
    public Pemain(int id, String username, String nama) {
        super(id, username, nama);
    }

    @Override public String getRole() { return "PEMAIN"; }

    @Override
    public JPanel tampilkanMenu(MainFrame f) {
        return UI.buatMenu("Halo, " + nama + "!", "Menu Pemain",
            UI.ubin("Mulai Game", IkonUtil.mulai(56), UI.HIJAU, e -> f.ganti(new LevelPanel(f))),
            UI.ubin("Leaderboard", IkonUtil.piala(56), UI.BIRU, e -> f.ganti(new LeaderboardPanel(f))),
            UI.ubin("Panduan Sampah", IkonUtil.buku(56), UI.ORANYE, e -> f.ganti(new PanduanPanel(f))),
            UI.ubin("Profil", IkonUtil.profil(56), UI.UNGU, e -> f.ganti(new ProfilPanel(f))),
            UI.tombol("Logout", UI.MERAH, e -> f.keLogin()));
    }

    private void pilihLevel(MainFrame f) {
        String[] opsi = {"Level 1 (Mudah)", "Level 2 (Sedang)", "Level 3 (Sulit)"};
        int pilih = JOptionPane.showOptionDialog(f, "Pilih level permainan:", "Mulai Game",
            JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opsi, opsi[0]);
        if (pilih < 0) return;
        int level = pilih + 1;
        try {
            List<Sampah> soal = new ArrayList<>(SampahDAO.ambilPerLevel(level));
            if (soal.isEmpty()) {
                JOptionPane.showMessageDialog(f, "Belum ada soal untuk level ini.");
                return;
            }
            Collections.shuffle(soal);
            if (soal.size() > 10) soal = new ArrayList<>(soal.subList(0, 10));
            f.ganti(new GamePanel(f, level, soal));
        } catch (Exception ex) {
            UI.error(f, ex);
        }
    }
}

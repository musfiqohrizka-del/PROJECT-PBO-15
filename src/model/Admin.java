package model;

import gui.*;
import javax.swing.JPanel;

public class Admin extends Pengguna {
    public Admin(int id, String username, String nama) {
        super(id, username, nama);
    }

    @Override public String getRole() { return "ADMIN"; }

    @Override
    public JPanel tampilkanMenu(MainFrame f) {
        return UI.buatMenu("Halo, " + nama + "!", "Menu Admin",
            UI.ubin("Kelola Data Sampah", IkonUtil.papan(56), UI.HIJAU, e -> f.ganti(new AdminPanel(f))),
            UI.ubin("Leaderboard", IkonUtil.piala(56), UI.BIRU, e -> f.ganti(new LeaderboardPanel(f))),
            UI.ubin("Panduan Sampah", IkonUtil.buku(56), UI.ORANYE, e -> f.ganti(new PanduanPanel(f))),
            UI.ubin("Profil", IkonUtil.profil(56), UI.UNGU, e -> f.ganti(new ProfilPanel(f))),
            UI.tombol("Logout", UI.MERAH, e -> f.keLogin()));
    }
}

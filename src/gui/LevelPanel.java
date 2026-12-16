package gui;

import db.SampahDAO;
import db.SkorDAO;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.*;
import model.*;

public class LevelPanel extends LatarPanel {
    private final MainFrame frame;

    public LevelPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        add(UI.judul("Pilih Level"), BorderLayout.NORTH);

        int terbuka = 1;
        try {
            terbuka = SkorDAO.levelTerbuka(frame.getPenggunaAktif().getId());
        } catch (Exception ex) {
            UI.error(this, ex);
        }

        JPanel grid = new JPanel(new GridLayout(0, 5, 12, 12));
        grid.setOpaque(false);
        grid.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        for (int lv = 1; lv <= LevelConfig.JUMLAH_LEVEL; lv++) {
            final int level = lv;
            boolean buka = lv <= terbuka;
            Color warna;
            switch (LevelConfig.tingkat(lv)) {
                case 1: warna = UI.HIJAU; break;
                case 2: warna = UI.ORANYE; break;
                case 3: warna = UI.MERAH; break;
                default: warna = UI.UNGU;
            }
            String info = buka ? LevelConfig.jumlahSoal(lv) + " soal / " + LevelConfig.waktu(lv) + " dtk" : "Terkunci";
            String teks = "<html><center><b>Level " + lv + "</b><br>" + LevelConfig.namaTingkat(lv)
                + "<br><small>" + info + "</small></center></html>";
            JButton b = UI.ubin(teks, buka ? IkonUtil.mulai(34) : IkonUtil.gembok(34), warna, e -> mulai(level));
            b.setEnabled(buka);
            grid.add(b);
        }
        add(grid, BorderLayout.CENTER);

        JLabel ket = new JLabel("Buka level berikutnya dengan minimal " + LevelConfig.PERSEN_LULUS
            + "% jawaban benar.", SwingConstants.CENTER);
        JPanel bawah = new JPanel(new BorderLayout(0, 8));
        bawah.setOpaque(false);
        bawah.add(ket, BorderLayout.NORTH);
        bawah.add(UI.tombol("Kembali", UI.ABU, e -> frame.keMenu()), BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);
    }

    private void mulai(int level) {
        try {
            int tingkat = LevelConfig.tingkat(level);
            List<Sampah> semua = new ArrayList<>(tingkat == 0 ? SampahDAO.ambilSemua() : SampahDAO.ambilPerLevel(tingkat));
            if (semua.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Belum ada soal untuk level ini.");
                return;
            }
            Collections.shuffle(semua);
            int n = Math.min(LevelConfig.jumlahSoal(level), semua.size());
            frame.ganti(new GamePanel(frame, level, new ArrayList<>(semua.subList(0, n))));
        } catch (Exception ex) {
            UI.error(frame, ex);
        }
    }
}

package gui;

import java.awt.*;
import javax.swing.*;
import model.*;

public class HasilPanel extends LatarPanel {
    public HasilPanel(MainFrame frame, DapatDinilai sesi, int level, boolean waktuHabis) {
        setLayout(new GridBagLayout());

        JPanel kartu = UI.kartu(new BorderLayout(10, 10));
        kartu.setPreferredSize(new Dimension(580, 520));

        boolean lulus = sesi.getJumlahBenar() >= LevelConfig.minimalBenar(level);

        JPanel atas = new JPanel(new BorderLayout(0, 4));
        atas.setOpaque(false);
        Icon ikon = lulus ? IkonUtil.piala(90) : IkonUtil.tong(UI.ABU, 90);
        atas.add(new JLabel(ikon, SwingConstants.CENTER), BorderLayout.NORTH);
        atas.add(UI.judul(waktuHabis ? "Waktu Habis!" : "Game Selesai!"), BorderLayout.CENTER);
        kartu.add(atas, BorderLayout.NORTH);

        String pesan;
        Color warnaPesan;
        if (lulus) {
            warnaPesan = new Color(0, 128, 0); // hijau
            pesan = level < LevelConfig.JUMLAH_LEVEL
                ? "Selamat! Level " + (level + 1) + " terbuka."
                : "Hebat! Semua level sudah selesai!";
        } else {
            warnaPesan = Color.RED; // merah
            pesan = "Butuh minimal " + LevelConfig.minimalBenar(level)
                + " jawaban benar untuk membuka level berikutnya.";
        }

        JLabel lblPesan = label(pesan, 15);
        lblPesan.setForeground(warnaPesan);

        JPanel info = new JPanel(new GridLayout(5, 1, 4, 4));
        info.setOpaque(false);
        info.add(label("Level " + level + " (" + LevelConfig.namaTingkat(level) + ")", 18));
        info.add(label("Skor: " + sesi.getSkor(), 40));
        info.add(label("Jawaban benar: " + sesi.getJumlahBenar(), 20));
        info.add(label("Jawaban salah: " + sesi.getJumlahSalah(), 20));
        info.add(lblPesan);
        kartu.add(info, BorderLayout.CENTER);

        JPanel tombol = new JPanel(new GridLayout(1, 3, 10, 0));
        tombol.setOpaque(false);
        tombol.add(UI.tombol("Pilih Level", UI.ORANYE, e -> frame.ganti(new LevelPanel(frame))));
        tombol.add(UI.tombol("Menu", UI.HIJAU, e -> frame.keMenu()));
        tombol.add(UI.tombol("Leaderboard", UI.BIRU, e -> frame.ganti(new LeaderboardPanel(frame))));
        kartu.add(tombol, BorderLayout.SOUTH);

        add(kartu);
    }

    private JLabel label(String t, int size) {
        JLabel l = new JLabel(t, SwingConstants.CENTER);
        l.setFont(new Font("SansSerif", Font.BOLD, size));
        return l;
    }
}
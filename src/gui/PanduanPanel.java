package gui;

import java.awt.*;
import javax.swing.*;

public class PanduanPanel extends LatarPanel {
    public PanduanPanel(MainFrame frame) {
        setLayout(new BorderLayout(10, 10));
        setBackground(UI.BG);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        add(UI.judul("Panduan Memilah Sampah"), BorderLayout.NORTH);

        JPanel isi = new JPanel(new GridLayout(3, 1, 10, 10));
        isi.setOpaque(false);
        isi.add(kartu("ORGANIK", UI.HIJAU,
            "Berasal dari makhluk hidup & mudah terurai.<br>Contoh: kulit pisang, sisa nasi, daun kering.<br>Tempat sampah: hijau."));
        isi.add(kartu("ANORGANIK", UI.BIRU,
            "Sulit terurai, banyak yang bisa didaur ulang.<br>Contoh: botol plastik, kaleng, kaca, kardus.<br>Tempat sampah: kuning/biru."));
        isi.add(kartu("B3 (Bahan Berbahaya & Beracun)", UI.MERAH,
            "Mengandung zat berbahaya bagi manusia & lingkungan.<br>Contoh: baterai, lampu neon, obat kedaluwarsa, pestisida.<br>Tempat sampah: merah (jangan dicampur)."));
        add(isi, BorderLayout.CENTER);

        add(UI.tombol("Kembali", UI.HIJAU, e -> frame.keMenu()), BorderLayout.SOUTH);
    }

    private JPanel kartu(String judul, Color warna, String isi) {
        JPanel p = new JPanel(new BorderLayout(10, 5));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 10, 0, 0, warna),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)));
        JLabel j = new JLabel(judul);
        j.setFont(new Font("SansSerif", Font.BOLD, 20));
        j.setForeground(warna);
        p.add(j, BorderLayout.NORTH);
        JLabel t = new JLabel("<html>" + isi + "</html>");
        t.setFont(new Font("SansSerif", Font.PLAIN, 15));
        p.add(t, BorderLayout.CENTER);
        p.add(new JLabel(IkonUtil.tong(warna, 70)), BorderLayout.WEST);
        return p;
    }
}


package gui;

import db.PenggunaDAO;
import db.SkorDAO;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Pengguna;

public class ProfilPanel extends LatarPanel {
    private final MainFrame frame;

    public ProfilPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        add(UI.judul("Profil"), BorderLayout.NORTH);

        Pengguna p = frame.getPenggunaAktif();
        JPanel kartu = UI.kartu(new BorderLayout(10, 10));

        JPanel info = new JPanel(new GridLayout(0, 2, 10, 6));
        info.setOpaque(false);
        tambah(info, "Nama", p.getNama());
        tambah(info, "Username", p.getUsername());
        tambah(info, "Peran", p.getRole());

        DefaultTableModel model = new DefaultTableModel(
            new String[]{"Level", "Skor", "Benar", "Salah", "Waktu"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        try {
            int[] st = SkorDAO.statistik(p.getId());
            tambah(info, "Jumlah permainan", String.valueOf(st[0]));
            tambah(info, "Skor tertinggi", String.valueOf(st[1]));
            tambah(info, "Total skor", String.valueOf(st[2]));
            List<Object[]> riwayat = SkorDAO.riwayat(p.getId());
            for (Object[] r : riwayat) model.addRow(r);
        } catch (Exception ex) {
            UI.error(this, ex);
        }
        kartu.add(info, BorderLayout.NORTH);

        JTable tabel = new JTable(model);
        UI.stilTabel(tabel);
        JScrollPane sp = new JScrollPane(tabel);
        sp.setBorder(BorderFactory.createTitledBorder("10 Permainan Terakhir"));
        kartu.add(sp, BorderLayout.CENTER);
        add(kartu, BorderLayout.CENTER);

        JPanel tombol = new JPanel(new GridLayout(1, 2, 12, 0));
        tombol.setOpaque(false);
        tombol.add(UI.tombol("Ubah Password", UI.ORANYE, e -> ubahPassword()));
        tombol.add(UI.tombol("Kembali", UI.HIJAU, e -> frame.keMenu()));
        add(tombol, BorderLayout.SOUTH);
    }

    private void tambah(JPanel panel, String label, String isi) {
        JLabel l = new JLabel(label + ":", SwingConstants.RIGHT);
        l.setFont(new Font("SansSerif", Font.BOLD, 15));
        JLabel v = new JLabel(isi);
        v.setFont(new Font("SansSerif", Font.PLAIN, 15));
        panel.add(l);
        panel.add(v);
    }

    private void ubahPassword() {
        JPasswordField lama = new JPasswordField();
        JPasswordField baru = new JPasswordField();
        JPasswordField ulang = new JPasswordField();
        Object[] form = {"Password lama:", lama, "Password baru:", baru, "Ulangi password baru:", ulang};
        int ok = JOptionPane.showConfirmDialog(this, form, "Ubah Password", JOptionPane.OK_CANCEL_OPTION);
        if (ok != JOptionPane.OK_OPTION) return;

        String pl = new String(lama.getPassword());
        String pb = new String(baru.getPassword());
        String pu = new String(ulang.getPassword());
        if (pl.isEmpty() || pb.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom wajib diisi.");
            return;
        }
        if (pb.length() < 4) {
            JOptionPane.showMessageDialog(this, "Password baru minimal 4 karakter.");
            return;
        }
        if (!pb.equals(pu)) {
            JOptionPane.showMessageDialog(this, "Password baru dan pengulangannya tidak sama.");
            return;
        }
        try {
            boolean berhasil = PenggunaDAO.ubahPassword(frame.getPenggunaAktif().getId(), pl, pb);
            JOptionPane.showMessageDialog(this,
                berhasil ? "Password berhasil diubah." : "Password lama salah.");
        } catch (Exception ex) {
            UI.error(this, ex);
        }
    }
}
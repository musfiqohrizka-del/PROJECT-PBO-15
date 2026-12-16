package gui;

import db.SampahDAO;
import java.awt.*;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import model.Sampah;

/** CRUD data sampah oleh Admin (termasuk gambar). */
public class AdminPanel extends LatarPanel {
    private final MainFrame frame;
    private final DefaultTableModel model;
    private final JTable tabel;
    private final JTextField tfNama = new JTextField();
    private final JTextField tfPenjelasan = new JTextField();
    private final JTextField tfGambar = new JTextField();
    private final JLabel lblPreview = new JLabel("", SwingConstants.CENTER);
    private final JComboBox<String> cbKategori = new JComboBox<>(new String[]{"ORGANIK", "ANORGANIK", "B3"});
    private final JComboBox<Integer> cbLevel = new JComboBox<>(new Integer[]{1, 2, 3});
    private int idTerpilih = -1;

    public AdminPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(10, 10));
        setBackground(UI.BG);
        setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        add(UI.judul("Kelola Data Sampah"), BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID", "Nama", "Kategori", "Penjelasan", "Tingkat", "Gambar"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabel = new JTable(model);
        UI.stilTabel(tabel);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.getColumnModel().getColumn(0).setMaxWidth(50);
        tabel.getColumnModel().getColumn(4).setMaxWidth(60);
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) isiForm();
        });
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        // preview gambar di kanan
        lblPreview.setPreferredSize(new Dimension(160, 160));
        lblPreview.setBorder(BorderFactory.createTitledBorder("Preview"));
        add(lblPreview, BorderLayout.EAST);

        // form
        JPanel gambarPanel = new JPanel(new BorderLayout(4, 0));
        gambarPanel.setOpaque(false);
        gambarPanel.add(tfGambar, BorderLayout.CENTER);
        JButton btnPilih = new JButton("...");
        btnPilih.addActionListener(e -> pilihGambar());
        gambarPanel.add(btnPilih, BorderLayout.EAST);

        JPanel form = new JPanel(new GridLayout(2, 5, 8, 8));
        form.setOpaque(false);
        form.add(new JLabel("Nama"));
        form.add(new JLabel("Kategori"));
        form.add(new JLabel("Penjelasan"));
        form.add(new JLabel("Tingkat (1=Mudah 2=Sedang 3=Sulit)"));
        form.add(new JLabel("Gambar (klik ... untuk pilih)"));
        form.add(tfNama);
        form.add(cbKategori);
        form.add(tfPenjelasan);
        form.add(cbLevel);
        form.add(gambarPanel);

        JPanel tombol = new JPanel(new GridLayout(1, 5, 8, 0));
        tombol.setOpaque(false);
        tombol.add(UI.tombol("Tambah", UI.HIJAU, e -> tambah()));
        tombol.add(UI.tombol("Ubah", UI.BIRU, e -> ubah()));
        tombol.add(UI.tombol("Hapus", UI.MERAH, e -> hapus()));
        tombol.add(UI.tombol("Bersihkan", UI.ABU, e -> bersihkan()));
        tombol.add(UI.tombol("Kembali", UI.ORANYE, e -> frame.keMenu()));

        JPanel bawah = new JPanel(new BorderLayout(8, 8));
        bawah.setOpaque(false);
        bawah.add(form, BorderLayout.CENTER);
        bawah.add(tombol, BorderLayout.SOUTH);
        add(bawah, BorderLayout.SOUTH);

        muatData();
    }

    /** Pilih file gambar, lalu otomatis disalin ke folder gambar/. */
    private void pilihGambar() {
        JFileChooser fc = new JFileChooser();
        fc.setFileFilter(new FileNameExtensionFilter("Gambar (png, jpg, gif)", "png", "jpg", "jpeg", "gif"));
        if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        File sumber = fc.getSelectedFile();
        try {
            File folder = new File(GambarUtil.FOLDER);
            if (!folder.exists()) folder.mkdirs();
            File tujuan = new File(folder, sumber.getName());
            if (!sumber.getCanonicalFile().equals(tujuan.getCanonicalFile()))
                Files.copy(sumber.toPath(), tujuan.toPath(), StandardCopyOption.REPLACE_EXISTING);
            tfGambar.setText(sumber.getName());
            tampilPreview();
        } catch (Exception ex) {
            UI.error(this, ex);
        }
    }

    private void tampilPreview() {
        ImageIcon ic = GambarUtil.muat(tfGambar.getText(), 140, 130);
        lblPreview.setIcon(ic);
        lblPreview.setText(ic == null ? "(tidak ada)" : "");
    }

    private void muatData() {
        model.setRowCount(0);
        try {
            List<Sampah> list = SampahDAO.ambilSemua();
            for (Sampah s : list)
                model.addRow(new Object[]{s.getId(), s.getNama(), s.getKategori(),
                    s.getPenjelasan(), s.getLevel(), s.getGambar()});
        } catch (Exception ex) {
            UI.error(this, ex);
        }
    }

    private void isiForm() {
        int r = tabel.getSelectedRow();
        if (r < 0) return;
        idTerpilih = (int) model.getValueAt(r, 0);
        tfNama.setText(model.getValueAt(r, 1).toString());
        cbKategori.setSelectedItem(model.getValueAt(r, 2).toString());
        tfPenjelasan.setText(model.getValueAt(r, 3).toString());
        cbLevel.setSelectedItem(model.getValueAt(r, 4));
        Object g = model.getValueAt(r, 5);
        tfGambar.setText(g == null ? "" : g.toString());
        tampilPreview();
    }

    private void bersihkan() {
        idTerpilih = -1;
        tfNama.setText("");
        tfPenjelasan.setText("");
        tfGambar.setText("");
        cbKategori.setSelectedIndex(0);
        cbLevel.setSelectedIndex(0);
        tabel.clearSelection();
        tampilPreview();
    }

    private boolean valid() {
        if (tfNama.getText().trim().isEmpty() || tfPenjelasan.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama dan penjelasan wajib diisi.");
            return false;
        }
        return true;
    }

    private String gambarOrNull() {
        String g = tfGambar.getText().trim();
        return g.isEmpty() ? null : g;
    }

    private void tambah() {
        if (!valid()) return;
        try {
            SampahDAO.tambah(tfNama.getText().trim(), (String) cbKategori.getSelectedItem(),
                tfPenjelasan.getText().trim(), (Integer) cbLevel.getSelectedItem(), gambarOrNull());
            muatData();
            bersihkan();
        } catch (Exception ex) {
            UI.error(this, ex);
        }
    }

    private void ubah() {
        if (idTerpilih < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel dulu.");
            return;
        }
        if (!valid()) return;
        try {
            SampahDAO.ubah(idTerpilih, tfNama.getText().trim(), (String) cbKategori.getSelectedItem(),
                tfPenjelasan.getText().trim(), (Integer) cbLevel.getSelectedItem(), gambarOrNull());
            muatData();
            bersihkan();
        } catch (Exception ex) {
            UI.error(this, ex);
        }
    }

    private void hapus() {
        if (idTerpilih < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel dulu.");
            return;
        }
        int ok = JOptionPane.showConfirmDialog(this, "Hapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (ok != JOptionPane.YES_OPTION) return;
        try {
            SampahDAO.hapus(idTerpilih);
            muatData();
            bersihkan();
        } catch (Exception ex) {
            UI.error(this, ex);
        }
    }
}

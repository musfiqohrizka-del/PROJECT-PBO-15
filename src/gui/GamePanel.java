package gui;

import db.SkorDAO;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import model.*;

public class GamePanel extends LatarPanel {
    private static final String[] KATEGORI = {"ORGANIK", "ANORGANIK", "B3"};
    private static final String[] LABEL = {"Organik", "Anorganik", "B3"};
    private static final Color[] WARNA = {UI.HIJAU, UI.BIRU, UI.MERAH};

    private final MainFrame frame;
    private final int level;
    private final int durasi;
    private final List<Sampah> soal;
    private final SesiGame sesi = new SesiGame();
    private TimerWorker timer;
    private int index = 0;
    private boolean sudahJawab = false, selesai = false;

    private final JLabel lblLevel = new JLabel();
    private final JLabel lblWaktu = new JLabel();
    private final JLabel lblSkor = new JLabel("Skor: 0", SwingConstants.RIGHT);
    private final JLabel lblNo = new JLabel("", SwingConstants.CENTER);
    private final JLabel lblNama = new JLabel("", SwingConstants.CENTER);
    private final JLabel lblGambar = new JLabel("", SwingConstants.CENTER);
    private final JLabel lblFeedback = new JLabel(" ", SwingConstants.CENTER);
    private final JTextArea txtPenjelasan = new JTextArea();
    private final JProgressBar barWaktu = new JProgressBar();
    private final JButton[] btnKat = new JButton[3];
    private JButton btnLanjut;

    public GamePanel(MainFrame frame, int level, List<Sampah> soal) {
        this.frame = frame;
        this.level = level;
        this.soal = soal;
        this.durasi = LevelConfig.waktu(level);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        Font f = new Font("SansSerif", Font.BOLD, 17);
        lblLevel.setText("Level " + level + " - " + LevelConfig.namaTingkat(level));
        JPanel info = new JPanel(new GridLayout(1, 3, 10, 0));
        info.setOpaque(false);
        for (JLabel l : new JLabel[]{lblLevel, lblNo, lblSkor}) {
            l.setFont(f);
            l.setForeground(UI.GELAP);
            info.add(l);
        }
        barWaktu.setMaximum(durasi);
        barWaktu.setValue(durasi);
        barWaktu.setForeground(UI.HIJAU);
        lblWaktu.setFont(f);
        lblWaktu.setForeground(UI.GELAP);
        lblWaktu.setText(durasi + " dtk");
        JPanel waktu = new JPanel(new BorderLayout(10, 0));
        waktu.setOpaque(false);
        waktu.add(barWaktu, BorderLayout.CENTER);
        waktu.add(lblWaktu, BorderLayout.EAST);
        JPanel header = new JPanel(new BorderLayout(0, 8));
        header.setOpaque(false);
        header.add(info, BorderLayout.NORTH);
        header.add(waktu, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        JPanel kartu = UI.kartu(new BorderLayout(5, 5));
        JLabel tanya = new JLabel("Sampah apakah ini?", SwingConstants.CENTER);
        tanya.setFont(new Font("SansSerif", Font.PLAIN, 18));
        lblNama.setFont(new Font("SansSerif", Font.BOLD, 30));
        lblFeedback.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblGambar.setPreferredSize(new Dimension(100, 180));

        txtPenjelasan.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtPenjelasan.setEditable(false);
        txtPenjelasan.setFocusable(false);
        txtPenjelasan.setLineWrap(true);
        txtPenjelasan.setWrapStyleWord(true);
        txtPenjelasan.setOpaque(false);
        txtPenjelasan.setForeground(UI.GELAP);

        JPanel feedback = new JPanel(new BorderLayout(0, 2));
        feedback.setOpaque(false);
        feedback.setPreferredSize(new Dimension(100, 80));
        feedback.add(lblFeedback, BorderLayout.NORTH);
        feedback.add(txtPenjelasan, BorderLayout.CENTER);

        JPanel bawahKartu = new JPanel(new BorderLayout(0, 4));
        bawahKartu.setOpaque(false);
        bawahKartu.add(lblNama, BorderLayout.NORTH);
        bawahKartu.add(feedback, BorderLayout.CENTER);
        kartu.add(tanya, BorderLayout.NORTH);
        kartu.add(lblGambar, BorderLayout.CENTER);
        kartu.add(bawahKartu, BorderLayout.SOUTH);
        add(kartu, BorderLayout.CENTER);

        JPanel bawah = new JPanel(new BorderLayout(10, 10));
        bawah.setOpaque(false);
        JPanel kat = new JPanel(new GridLayout(1, 3, 15, 0));
        kat.setOpaque(false);
        for (int i = 0; i < 3; i++) {
            final String k = KATEGORI[i];
            btnKat[i] = UI.ubin(LABEL[i], IkonUtil.tong(Color.WHITE, 52), WARNA[i], e -> jawab(k));
            btnKat[i].setPreferredSize(new Dimension(100, 105));
            kat.add(btnKat[i]);
        }
        bawah.add(kat, BorderLayout.CENTER);

        JPanel aksi = new JPanel(new GridLayout(1, 2, 15, 0));
        aksi.setOpaque(false);
        btnLanjut = UI.tombol("Lanjut", UI.ORANYE, e -> lanjut());
        aksi.add(UI.tombol("Keluar", UI.ABU, e -> keluar()));
        aksi.add(btnLanjut);
        bawah.add(aksi, BorderLayout.SOUTH);
        add(bawah, BorderLayout.SOUTH);

        tampilkanSoal();
        mulaiTimer();
    }

    private void mulaiTimer() {
        timer = new TimerWorker(durasi,
            sisa -> {
                lblWaktu.setText(sisa + " dtk");
                barWaktu.setValue(sisa);
                barWaktu.setForeground(sisa <= 10 ? UI.MERAH : UI.HIJAU);
            },
            () -> selesaiGame(true));
        timer.execute();
    }

    private void tampilkanSoal() {
        Sampah s = soal.get(index);
        sudahJawab = false;
        lblNo.setText("Soal " + (index + 1) + "/" + soal.size());
        lblNama.setText(s.getNama());
        ImageIcon ic = GambarUtil.muat(s.getGambar(), 280, 170);
        if (ic != null) {
            lblGambar.setIcon(ic);
            lblGambar.setText("");
        } else {
            lblGambar.setIcon(null);
            lblGambar.setText("(gambar belum tersedia)");
        }
        lblFeedback.setText(" ");
        lblFeedback.setIcon(null);
        txtPenjelasan.setText("");
        for (JButton b : btnKat) b.setEnabled(true);
        btnLanjut.setEnabled(false);
    }

    private void jawab(String kategori) {
        if (sudahJawab || selesai) return;
        sudahJawab = true;
        Sampah s = soal.get(index);
        boolean benar = s.cekJawaban(kategori);
        sesi.tambahJawaban(benar);
        lblSkor.setText("Skor: " + sesi.getSkor());

        if (benar) {
            SuaraUtil.benar();
            lblFeedback.setForeground(new Color(46, 125, 50));
            lblFeedback.setText("Benar! +" + DapatDinilai.POIN_BENAR + " poin");
            txtPenjelasan.setText("");
        } else {
            SuaraUtil.salah();
            lblFeedback.setForeground(new Color(198, 40, 40));
            lblFeedback.setText("Salah! " + s.getNama() + " termasuk " + s.getKategori() + ".");
            txtPenjelasan.setText(s.getPenjelasan());
        }
        lblFeedback.setIcon(benar ? IkonUtil.centang(32) : IkonUtil.silang(32));
        for (JButton b : btnKat) b.setEnabled(false);
        btnLanjut.setText(index == soal.size() - 1 ? "Lihat Hasil" : "Lanjut");
        btnLanjut.setEnabled(true);
    }

    private void lanjut() {
        if (index >= soal.size() - 1) {
            selesaiGame(false);
        } else {
            index++;
            tampilkanSoal();
        }
    }

    private void keluar() {
        int ok = JOptionPane.showConfirmDialog(this, "Keluar dari game? Skor tidak akan disimpan.",
            "Keluar", JOptionPane.YES_NO_OPTION);
        if (ok != JOptionPane.YES_OPTION) return;
        selesai = true;
        timer.cancel(true);
        frame.keMenu();
    }

    private void selesaiGame(boolean waktuHabis) {
        if (selesai) return;
        selesai = true;
        timer.cancel(true);
        if (waktuHabis) SuaraUtil.waktuHabis();
        try {
            SkorDAO.simpan(frame.getPenggunaAktif().getId(), sesi, level);
        } catch (Exception ex) {
            UI.error(this, ex);
        }
        frame.ganti(new HasilPanel(frame, sesi, level, waktuHabis));
    }
}
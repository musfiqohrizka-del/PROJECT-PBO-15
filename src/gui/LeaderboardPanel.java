package gui;

import db.SkorDAO;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.LevelConfig;

public class LeaderboardPanel extends LatarPanel {
    private final DefaultTableModel model;
    private final JComboBox<String> cbLevel;

    public LeaderboardPanel(MainFrame frame) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel jdl = UI.judul("Leaderboard - 10 Skor Tertinggi");
        jdl.setIcon(IkonUtil.piala(44));
        jdl.setIconTextGap(12);

        String[] opsi = new String[LevelConfig.JUMLAH_LEVEL + 1];
        opsi[0] = "Semua Level";
        for (int i = 1; i <= LevelConfig.JUMLAH_LEVEL; i++) opsi[i] = "Level " + i;
        cbLevel = new JComboBox<>(opsi);

        JPanel filter = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        filter.setOpaque(false);
        filter.add(new JLabel("Tampilkan:"));
        filter.add(cbLevel);

        JPanel atas = new JPanel(new BorderLayout(0, 8));
        atas.setOpaque(false);
        atas.add(jdl, BorderLayout.NORTH);
        atas.add(filter, BorderLayout.CENTER);
        add(atas, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"#", "Nama", "Level", "Skor", "Benar", "Salah", "Waktu"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabel = new JTable(model);
        UI.stilTabel(tabel);
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        add(UI.tombol("Kembali", UI.HIJAU, e -> frame.keMenu()), BorderLayout.SOUTH);

        cbLevel.addActionListener(e -> muat());
        muat();
    }

    private void muat() {
        model.setRowCount(0);
        try {
            List<Object[]> data = SkorDAO.leaderboard(cbLevel.getSelectedIndex());
            for (Object[] row : data) model.addRow(row);
        } catch (Exception ex) {
            UI.error(this, ex);
        }
    }
}
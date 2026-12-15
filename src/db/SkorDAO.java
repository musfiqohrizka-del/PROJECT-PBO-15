package db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.*;
public class SkorDAO {

    public static void simpan(int penggunaId, DapatDinilai sesi, int level) throws SQLException {
        String sql = "INSERT INTO skor (pengguna_id, skor, benar, salah, level) VALUES (?,?,?,?,?)";
        try (Connection c = Koneksi.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, penggunaId);
            ps.setInt(2, sesi.getSkor());
            ps.setInt(3, sesi.getJumlahBenar());
            ps.setInt(4, sesi.getJumlahSalah());
            ps.setInt(5, level);
            ps.executeUpdate();
        }
    }

    /** 10 skor tertinggi. Kolom: Nama, Level, Skor, Benar, Salah, Waktu. */
    public static List<Object[]> leaderboard() throws SQLException {
        String sql = "SELECT p.nama, s.level, s.skor, s.benar, s.salah, s.waktu "
                   + "FROM skor s JOIN pengguna p ON p.id = s.pengguna_id "
                   + "ORDER BY s.skor DESC, s.waktu ASC LIMIT 10";
        List<Object[]> data = new ArrayList<>();
        try (Connection c = Koneksi.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            int no = 1;
            while (rs.next()) {
                data.add(new Object[]{no++, rs.getString("nama"), rs.getInt("level"),
                    rs.getInt("skor"), rs.getInt("benar"), rs.getInt("salah"),
                    rs.getTimestamp("waktu").toString().substring(0, 16)});
            }
        }
        return data;
    }

        /** Leaderboard 10 teratas. level = 0 berarti semua level. */
    public static List<Object[]> leaderboard(int level) throws SQLException {
        String sql = "SELECT p.nama, s.level, s.skor, s.benar, s.salah, s.waktu "
                + "FROM skor s JOIN pengguna p ON p.id = s.pengguna_id "
                + (level > 0 ? "WHERE s.level = ? " : "")
                + "ORDER BY s.skor DESC, s.waktu ASC LIMIT 10";
        List<Object[]> data = new ArrayList<>();
        try (Connection c = Koneksi.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            if (level > 0) ps.setInt(1, level);
            try (ResultSet rs = ps.executeQuery()) {
                int no = 1;
                while (rs.next()) {
                    data.add(new Object[]{no++, rs.getString("nama"), rs.getInt("level"),
                        rs.getInt("skor"), rs.getInt("benar"), rs.getInt("salah"),
                        rs.getTimestamp("waktu").toString().substring(0, 16)});
                }
            }
        }
        return data;
    }

    /** 10 permainan terakhir milik satu pemain. */
    public static List<Object[]> riwayat(int penggunaId) throws SQLException {
        String sql = "SELECT level, skor, benar, salah, waktu FROM skor "
                + "WHERE pengguna_id=? ORDER BY waktu DESC, id DESC LIMIT 10";
        List<Object[]> data = new ArrayList<>();
        try (Connection c = Koneksi.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, penggunaId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    data.add(new Object[]{rs.getInt("level"), rs.getInt("skor"), rs.getInt("benar"),
                        rs.getInt("salah"), rs.getTimestamp("waktu").toString().substring(0, 16)});
                }
            }
        }
        return data;
    }

    /** {jumlah main, skor tertinggi, total skor} */
    public static int[] statistik(int penggunaId) throws SQLException {
        String sql = "SELECT COUNT(*), COALESCE(MAX(skor),0), COALESCE(SUM(skor),0) FROM skor WHERE pengguna_id=?";
        try (Connection c = Koneksi.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, penggunaId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return new int[]{rs.getInt(1), rs.getInt(2), rs.getInt(3)};
            }
        }
    }
    /** Level tertinggi yang sudah terbuka untuk pemain ini (minimal 1). */
    public static int levelTerbuka(int penggunaId) throws SQLException {
        String sql = "SELECT level, MAX(benar) FROM skor WHERE pengguna_id=? GROUP BY level";
        java.util.Map<Integer, Integer> terbaik = new java.util.HashMap<>();
        try (Connection c = Koneksi.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, penggunaId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) terbaik.put(rs.getInt(1), rs.getInt(2));
            }
        }
        int terbuka = 1;
        for (int lv = 1; lv < LevelConfig.JUMLAH_LEVEL; lv++) {
            if (terbaik.getOrDefault(lv, 0) >= LevelConfig.minimalBenar(lv)) terbuka = lv + 1;
            else break;
        }
        return terbuka;
    }
}

package db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.*;

public class SampahDAO {

    private static Sampah baca(ResultSet rs) throws SQLException {
        return SampahFactory.buat(rs.getInt("id"), rs.getString("nama"),
            rs.getString("kategori"), rs.getString("penjelasan"), rs.getInt("level"), rs.getString("gambar"));
    }

    public static List<Sampah> ambilSemua() throws SQLException {
        List<Sampah> list = new ArrayList<>();
        try (Connection c = Koneksi.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM sampah ORDER BY level, id")) {
            while (rs.next()) list.add(baca(rs));
        }
        return list;
    }

    public static List<Sampah> ambilPerLevel(int level) throws SQLException {
        List<Sampah> list = new ArrayList<>();
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM sampah WHERE level=?")) {
            ps.setInt(1, level);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(baca(rs));
            }
        }
        return list;
    }

    public static void tambah(String nama, String kategori, String penjelasan, int level, String gambar) throws SQLException {
        String sql = "INSERT INTO sampah (nama, kategori, penjelasan, level, gambar) VALUES (?,?,?,?,?)";
        try (Connection c = Koneksi.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nama);
            ps.setString(2, kategori);
            ps.setString(3, penjelasan);
            ps.setInt(4, level);
            ps.setString(5, gambar);
            ps.executeUpdate();
        }
    }

    public static void ubah(int id, String nama, String kategori, String penjelasan, int level, String gambar) throws SQLException {
        String sql = "UPDATE sampah SET nama=?, kategori=?, penjelasan=?, level=?, gambar=? WHERE id=?";
        try (Connection c = Koneksi.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nama);
            ps.setString(2, kategori);
            ps.setString(3, penjelasan);
            ps.setInt(4, level);
            ps.setString(5, gambar);
            ps.setInt(6, id);
            ps.executeUpdate();
        }
    }

    public static void hapus(int id) throws SQLException {
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM sampah WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}

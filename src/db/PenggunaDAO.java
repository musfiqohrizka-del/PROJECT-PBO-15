package db;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.*;
import model.*;

public class PenggunaDAO {

    public static String hash(String teks) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] b = md.digest(teks.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte x : b) sb.append(String.format("%02x", x));
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /** Return Pemain/Admin sesuai role, atau null jika login gagal. */
    public static Pengguna login(String username, String password) throws SQLException {
        String sql = "SELECT id, username, nama, role FROM pengguna WHERE username=? AND password=?";
        try (Connection c = Koneksi.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, hash(password));
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                int id = rs.getInt("id");
                String nama = rs.getString("nama");
                if ("ADMIN".equals(rs.getString("role"))) return new Admin(id, username, nama);
                return new Pemain(id, username, nama);
            }
        }
    }

    /** Daftar akun baru (selalu sebagai PEMAIN). false jika username sudah dipakai. */
    public static boolean daftar(String username, String password, String nama) throws SQLException {
        String sql = "INSERT INTO pengguna (username, password, nama, role) VALUES (?,?,?,'PEMAIN')";
        try (Connection c = Koneksi.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, hash(password));
            ps.setString(3, nama);
            ps.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException e) {
            return false;
        }
    }
    /** Ubah password. Return false kalau password lama salah. */
    public static boolean ubahPassword(int id, String lama, String baru) throws SQLException {
        String sql = "UPDATE pengguna SET password=? WHERE id=? AND password=?";
        try (Connection c = Koneksi.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, hash(baru));
            ps.setInt(2, id);
            ps.setString(3, hash(lama));
            return ps.executeUpdate() > 0;
        }
    }
}

package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Latihan Mandiri: Operasi CRUD tabel anggota dengan PreparedStatement dan try-with-resources.
 * Anggota uji NPM 2410099999 ditambahkan lalu dihapus lagi agar program dapat dijalankan berulang kali.
 */
public class CrudAnggotaKonsol {

    public static void main(String[] args) throws SQLException {
        tampilkanSemua();

        String npmUji = "2410099999";
        int id = tambah(npmUji, "Andi Uji Coba", "Teknik Informatika", "andi.uji@contoh.com");
        System.out.println("\nAnggota baru disimpan dengan id " + id);

        cariNama("uji");
        ubahEmail(npmUji, "andi.baru@contoh.com");
        hapusNpm(npmUji);

        System.out.println("\nUji hapus anggota 2410010001 (memiliki data peminjaman):");
        try {
            hapusNpm("2410010001");
        } catch (SQLException e) {
            System.out.println("Gagal menghapus anggota 2410010001: " + e.getMessage());
        }

        tampilkanSemua();
    }

    /** CREATE: menyimpan anggota baru dan mengembalikan id yang dibuat MySQL. */
    static int tambah(String npm, String nama, String prodi, String email) throws SQLException {
        String sql = "INSERT INTO anggota (npm, nama, prodi, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql,
                        Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, npm);
            ps.setString(2, nama);
            ps.setString(3, prodi);
            ps.setString(4, email);
            ps.executeUpdate();

            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return kunci.getInt(1);
            }
        }
    }

    /** READ: menampilkan NPM, nama, dan prodi, diurutkan berdasarkan NPM. */
    static void tampilkanSemua() throws SQLException {
        String sql = "SELECT npm, nama, prodi FROM anggota ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            System.out.println("\nDaftar anggota:");
            while (rs.next()) {
                System.out.printf("%-12s %-20s %s%n",
                        rs.getString("npm"),
                        rs.getString("nama"),
                        rs.getString("prodi"));
            }
        }
    }

    /** READ dengan parameter: menampilkan anggota yang namanya mengandung kata tertentu. */
    static void cariNama(String kata) throws SQLException {
        String sql = "SELECT npm, nama, prodi, email FROM anggota WHERE nama LIKE ? ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + kata + "%");
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\nHasil pencarian nama \"" + kata + "\":");
                while (rs.next()) {
                    System.out.printf("  %-12s %-20s %-20s %s%n",
                            rs.getString("npm"),
                            rs.getString("nama"),
                            rs.getString("prodi"),
                            rs.getString("email"));
                }
            }
        }
    }

    /** UPDATE: mengubah email berdasarkan NPM dan mencetak jumlah baris terpengaruh. */
    static void ubahEmail(String npm, String emailBaru) throws SQLException {
        String sql = "UPDATE anggota SET email = ? WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emailBaru);
            ps.setString(2, npm);
            int baris = ps.executeUpdate();
            System.out.println("\nEmail diubah untuk NPM " + npm + ", baris terpengaruh: " + baris);
        }
    }

    /** DELETE: menghapus anggota berdasarkan NPM. */
    static void hapusNpm(String npm) throws SQLException {
        String sql = "DELETE FROM anggota WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, npm);
            int baris = ps.executeUpdate();
            System.out.println("Anggota dihapus (NPM " + npm + "), baris terpengaruh: " + baris);
        }
    }
}

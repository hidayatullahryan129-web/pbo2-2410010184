package id.ac.uniska.pbo2.p10.mvc.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.p10.mvc.siperpus.config.Database;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.LaporanDao;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.StatusPeminjaman;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Implementasi LaporanDao menggunakan JDBC sesuai skema pbo2_perpustakaan. */
public class LaporanDaoJdbc implements LaporanDao {

    private static final String SELECT_PEMINJAMAN = "SELECT p.id, a.npm, a.nama, b.kode, b.judul, "
            + "p.tanggal_pinjam, p.jatuh_tempo, p.tanggal_kembali, p.denda "
            + "FROM peminjaman p "
            + "JOIN anggota a ON a.id = p.anggota_id "
            + "JOIN buku b ON b.id = p.buku_id ";

    @Override
    public List<BarisLaporan> peminjamanAktif() {
        String sql = SELECT_PEMINJAMAN
                + "WHERE p.tanggal_kembali IS NULL "
                + "ORDER BY p.jatuh_tempo ASC, p.id ASC";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<BarisLaporan> hasil = new ArrayList<>();
            while (rs.next()) {
                hasil.add(bacaBarisLaporan(rs));
            }
            return hasil;
        } catch (SQLException e) {
            throw new DataAksesException("Laporan peminjaman aktif gagal dibaca.", e);
        }
    }

    @Override
    public List<BarisLaporan> peminjaman(LocalDate dari, LocalDate sampai,
            StatusPeminjaman status, LocalDate acuan) {
        StringBuilder sql = new StringBuilder(SELECT_PEMINJAMAN)
                .append("WHERE p.tanggal_pinjam BETWEEN ? AND ?");
        List<Object> parameter = new ArrayList<>(List.of(Date.valueOf(dari), Date.valueOf(sampai)));

        switch (status) {
            case BELUM_KEMBALI -> sql.append(" AND p.tanggal_kembali IS NULL");
            case TERLAMBAT -> {
                sql.append(" AND p.tanggal_kembali IS NULL AND p.jatuh_tempo < ?");
                parameter.add(Date.valueOf(acuan));
            }
            case SUDAH_KEMBALI -> sql.append(" AND p.tanggal_kembali IS NOT NULL");
            default -> {
                // SEMUA: tanpa kondisi tambahan
            }
        }
        sql.append(" ORDER BY p.tanggal_pinjam, p.id");

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < parameter.size(); i++) {
                ps.setObject(i + 1, parameter.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                List<BarisLaporan> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(bacaBarisLaporan(rs));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Laporan peminjaman gagal dibaca.", e);
        }
    }

    @Override
    public List<RekapBuku> rekapBuku(LocalDate dari, LocalDate sampai) {
        String sql = "SELECT b.kode, b.judul, COUNT(p.id) AS total_pinjam "
                + "FROM peminjaman p "
                + "JOIN buku b ON b.id = p.buku_id "
                + "WHERE p.tanggal_pinjam BETWEEN ? AND ? "
                + "GROUP BY b.id, b.kode, b.judul "
                + "ORDER BY total_pinjam DESC, b.kode ASC";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(dari));
            ps.setDate(2, Date.valueOf(sampai));
            try (ResultSet rs = ps.executeQuery()) {
                List<RekapBuku> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(new RekapBuku(
                            rs.getString("kode"),
                            rs.getString("judul"),
                            rs.getInt("total_pinjam")));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Rekap buku gagal dibaca.", e);
        }
    }

    private BarisLaporan bacaBarisLaporan(ResultSet rs) throws SQLException {
        Date tglKembali = rs.getDate("tanggal_kembali");
        return new BarisLaporan(
                rs.getInt("id"),
                rs.getString("npm"),
                rs.getString("nama"),
                rs.getString("kode"),
                rs.getString("judul"),
                rs.getDate("tanggal_pinjam").toLocalDate(),
                rs.getDate("jatuh_tempo").toLocalDate(),
                tglKembali != null ? tglKembali.toLocalDate() : null,
                rs.getInt("denda"));
    }
}
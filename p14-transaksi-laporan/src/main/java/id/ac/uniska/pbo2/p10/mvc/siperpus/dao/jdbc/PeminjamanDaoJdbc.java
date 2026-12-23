package id.ac.uniska.pbo2.p10.mvc.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.p10.mvc.siperpus.config.Database;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Peminjaman;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.StatusPeminjaman;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class PeminjamanDaoJdbc implements PeminjamanDao {

    @Override
    public List<Peminjaman> semua() {
        String sql = "SELECT id, id_anggota, id_buku, tanggal_pinjam, jatuh_tempo, "
                + "tanggal_kembali, denda, status FROM peminjaman ORDER BY id DESC";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Peminjaman> hasil = new ArrayList<>();
            while (rs.next()) {
                hasil.add(bacaBaris(rs));
            }
            return hasil;
        } catch (SQLException e) {
            throw new DataAksesException("Data peminjaman gagal dibaca.", e);
        }
    }

    @Override
    public Peminjaman cariId(int id) {
        String sql = "SELECT id, id_anggota, id_buku, tanggal_pinjam, jatuh_tempo, "
                + "tanggal_kembali, denda, status FROM peminjaman WHERE id = ?";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? bacaBaris(rs) : null;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data peminjaman gagal dibaca.", e);
        }
    }

    @Override
    public int hitungAktifByAnggota(int idAnggota) {
        String sql = "SELECT COUNT(*) FROM peminjaman WHERE id_anggota = ? AND status = 'DIPINJAM'";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAnggota);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menghitung peminjaman aktif.", e);
        }
    }

    @Override
    public Peminjaman tambah(Peminjaman p) {
        String sql = "INSERT INTO peminjaman (id_anggota, id_buku, tanggal_pinjam, jatuh_tempo, "
                + "tanggal_kembali, denda, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.idAnggota());
            ps.setInt(2, p.idBuku());
            ps.setDate(3, Date.valueOf(p.tanggalPinjam()));
            ps.setDate(4, Date.valueOf(p.jatuhTempo()));
            if (p.tanggalKembali() != null) {
                ps.setDate(5, Date.valueOf(p.tanggalKembali()));
            } else {
                ps.setNull(5, Types.DATE);
            }
            ps.setInt(6, p.denda());
            ps.setString(7, p.status().name());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return p.denganId(kunci.getInt(1));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Peminjaman gagal disimpan.", e);
        }
    }

    @Override
    public void ubah(Peminjaman p) {
        String sql = "UPDATE peminjaman SET id_anggota = ?, id_buku = ?, tanggal_pinjam = ?, "
                + "jatuh_tempo = ?, tanggal_kembali = ?, denda = ?, status = ? WHERE id = ?";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.idAnggota());
            ps.setInt(2, p.idBuku());
            ps.setDate(3, Date.valueOf(p.tanggalPinjam()));
            ps.setDate(4, Date.valueOf(p.jatuhTempo()));
            if (p.tanggalKembali() != null) {
                ps.setDate(5, Date.valueOf(p.tanggalKembali()));
            } else {
                ps.setNull(5, Types.DATE);
            }
            ps.setInt(6, p.denda());
            ps.setString(7, p.status().name());
            ps.setInt(8, p.id());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Peminjaman gagal diperbarui.", e);
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM peminjaman WHERE id = ?";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Peminjaman gagal dihapus.", e);
        }
    }

    private Peminjaman bacaBaris(ResultSet rs) throws SQLException {
        Date tglKembali = rs.getDate("tanggal_kembali");
        return new Peminjaman(
                rs.getInt("id"),
                rs.getInt("id_anggota"),
                rs.getInt("id_buku"),
                rs.getDate("tanggal_pinjam").toLocalDate(),
                rs.getDate("jatuh_tempo").toLocalDate(),
                tglKembali != null ? tglKembali.toLocalDate() : null,
                rs.getInt("denda"),
                StatusPeminjaman.valueOf(rs.getString("status")));
    }
}
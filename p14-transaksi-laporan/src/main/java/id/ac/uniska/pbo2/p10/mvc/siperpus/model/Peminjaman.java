package id.ac.uniska.pbo2.p10.mvc.siperpus.model;

import java.time.LocalDate;

public record Peminjaman(
        int id,
        int idAnggota,
        int idBuku,
        LocalDate tanggalPinjam,
        LocalDate jatuhTempo,
        LocalDate tanggalKembali,
        int denda,
        StatusPeminjaman status) {

    public Peminjaman denganId(int idBaru) {
        return new Peminjaman(idBaru, idAnggota, idBuku, tanggalPinjam,
                jatuhTempo, tanggalKembali, denda, status);
    }
}
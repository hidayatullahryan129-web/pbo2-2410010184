package id.ac.uniska.pbo2.p10.mvc.siperpus.dao;

import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Peminjaman;
import java.util.List;

/** Kontrak akses data transaksi peminjaman. */
public interface PeminjamanDao {

    List<Peminjaman> semua();

    Peminjaman cariId(int id);

    int hitungAktifByAnggota(int idAnggota);

    Peminjaman tambah(Peminjaman peminjaman);

    void ubah(Peminjaman peminjaman);

    void hapus(int id);
}
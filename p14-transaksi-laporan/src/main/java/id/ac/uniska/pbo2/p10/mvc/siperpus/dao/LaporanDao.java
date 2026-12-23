package id.ac.uniska.pbo2.p10.mvc.siperpus.dao;

import id.ac.uniska.pbo2.p10.mvc.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.StatusPeminjaman;
import java.time.LocalDate;
import java.util.List;

/** Kontrak akses data untuk laporan peminjaman. */
public interface LaporanDao {

    List<BarisLaporan> peminjamanAktif();

    List<BarisLaporan> peminjaman(LocalDate dari, LocalDate sampai,
            StatusPeminjaman status, LocalDate acuan);

    List<RekapBuku> rekapBuku(LocalDate dari, LocalDate sampai);
}
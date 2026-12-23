package id.ac.uniska.pbo2.p10.mvc.siperpus.controller;

import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Anggota;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Buku;
import id.ac.uniska.pbo2.p10.mvc.siperpus.service.AturanPeminjamanException;
import id.ac.uniska.pbo2.p10.mvc.siperpus.service.PeminjamanService;
import id.ac.uniska.pbo2.p10.mvc.siperpus.util.Format;
import id.ac.uniska.pbo2.p10.mvc.siperpus.view.PanelPeminjaman;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.LaporanDao;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

/** Penghubung antara PanelPeminjaman dan PeminjamanService. */
public class PeminjamanController {

    private static final DateTimeFormatter FORMAT_INPUT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final PeminjamanService service;
    private final AnggotaDao anggotaDao;
    private final BukuDao bukuDao;
    private final LaporanDao laporanDao;
    private final PanelPeminjaman view;

    public PeminjamanController(PeminjamanService service, AnggotaDao anggotaDao,
            BukuDao bukuDao, LaporanDao laporanDao, PanelPeminjaman view) {
        this.service = service;
        this.anggotaDao = anggotaDao;
        this.bukuDao = bukuDao;
        this.laporanDao = laporanDao;
        this.view = view;

        this.view.setTanggal(LocalDate.now().format(FORMAT_INPUT));
        this.view.getPinjamButton().addActionListener(e -> pinjam());
        this.view.getKembalikanButton().addActionListener(e -> kembalikan());

        segarkan();
    }

    /** Memuat ulang pilihan anggota, buku, dan tabel peminjaman aktif. */
    public void segarkan() {
        try {
            List<Anggota> anggota = anggotaDao.semua();
            List<Buku> buku = bukuDao.semua();
            LocalDate hariIni = LocalDate.now();
            List<BarisLaporan> aktif = laporanDao.peminjamanAktif();

            view.tampilkanPilihan(anggota, buku);
            view.tampilkanPeminjamanAktif(aktif, hariIni);
        } catch (DataAksesException e) {
            view.tampilkanKesalahan("Gagal memuat data peminjaman: " + e.getMessage());
        }
    }

    private void pinjam() {
        Anggota anggota = view.getAnggotaTerpilih();
        Buku buku = view.getBukuTerpilih();

        if (anggota == null || buku == null) {
            view.tampilkanPeringatan("Pilih anggota dan buku terlebih dahulu.");
            return;
        }

        LocalDate tanggalPinjam = bacaTanggal(view.getTanggalPinjam());
        if (tanggalPinjam == null) {
            view.tampilkanPeringatan("Format tanggal pinjam harus dd/mm/yyyy.");
            return;
        }

        try {
            service.pinjam(anggota.id(), buku.id(), tanggalPinjam);
            view.tampilkanInfo("Peminjaman berhasil dicatat.");
            segarkan();
        } catch (AturanPeminjamanException e) {
            view.tampilkanPeringatan(e.getMessage());
        } catch (DataAksesException e) {
            view.tampilkanKesalahan("Terjadi kesalahan database: " + e.getMessage());
        }
    }

    private void kembalikan() {
        BarisLaporan terpilih = view.getPeminjamanTerpilih();
        if (terpilih == null) {
            view.tampilkanPeringatan("Pilih baris peminjaman yang ingin dikembalikan.");
            return;
        }

        LocalDate tanggalKembali = bacaTanggal(view.getTanggalKembali());
        if (tanggalKembali == null) {
            view.tampilkanPeringatan("Format tanggal kembali harus dd/mm/yyyy.");
            return;
        }

        if (!view.konfirmasi("Kembalikan buku \"" + terpilih.judulBuku() + "\"?")) {
            return;
        }

        try {
            var hasil = service.kembalikan(terpilih.idPeminjaman(), tanggalKembali);
            int denda = hasil.denda();
            String pesan = denda > 0
                    ? "Buku dikembalikan. Denda keterlambatan: " + Format.rupiah(denda)
                    : "Buku berhasil dikembalikan tepat waktu.";
            view.tampilkanInfo(pesan);
            segarkan();
        } catch (AturanPeminjamanException e) {
            view.tampilkanPeringatan(e.getMessage());
        } catch (DataAksesException e) {
            view.tampilkanKesalahan("Terjadi kesalahan database: " + e.getMessage());
        }
    }

    private LocalDate bacaTanggal(String teks) {
        if (teks == null || teks.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(teks.trim(), FORMAT_INPUT);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}
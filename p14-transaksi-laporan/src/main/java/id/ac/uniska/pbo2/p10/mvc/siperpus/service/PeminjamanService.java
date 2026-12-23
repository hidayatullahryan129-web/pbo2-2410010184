package id.ac.uniska.pbo2.p10.mvc.siperpus.service;

import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Anggota;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Buku;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Peminjaman;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.StatusPeminjaman;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.logging.Logger;

/** Logika bisnis peminjaman, pengembalian, dan perpanjangan buku. */
public class PeminjamanService {

    public static final int MAKS_PINJAM = 3;
    public static final int LAMA_PINJAM_HARI = 7;
    public static final int DENDA_PER_HARI = 1000;

    private static final Logger LOG = Logger.getLogger(PeminjamanService.class.getName());

    private final BukuDao bukuDao;
    private final AnggotaDao anggotaDao;
    private final PeminjamanDao peminjamanDao;

    public PeminjamanService(BukuDao bukuDao, AnggotaDao anggotaDao, PeminjamanDao peminjamanDao) {
        this.bukuDao = bukuDao;
        this.anggotaDao = anggotaDao;
        this.peminjamanDao = peminjamanDao;
    }

    /** Mencatat peminjaman buku baru oleh anggota. */
    public Peminjaman pinjam(int idAnggota, int idBuku, LocalDate tanggalPinjam)
            throws AturanPeminjamanException {
        Anggota anggota = anggotaDao.cariId(idAnggota);
        if (anggota == null) {
            throw new AturanPeminjamanException("Anggota tidak ditemukan.");
        }

        Buku buku = bukuDao.cariId(idBuku);
        if (buku == null) {
            throw new AturanPeminjamanException("Buku tidak ditemukan.");
        }

        if (buku.stok() <= 0) {
            throw new AturanPeminjamanException("Stok buku \"" + buku.judul() + "\" sedang habis.");
        }

        int sedangDipinjam = peminjamanDao.hitungAktifByAnggota(idAnggota);
        if (sedangDipinjam >= MAKS_PINJAM) {
            throw new AturanPeminjamanException(
                    "Anggota sudah mencapai batas maksimal " + MAKS_PINJAM + " buku yang dipinjam.");
        }

        LocalDate jatuhTempo = tanggalPinjam.plusDays(LAMA_PINJAM_HARI);
        Peminjaman baru = new Peminjaman(
                0,
                anggota.id(),
                buku.id(),
                tanggalPinjam,
                jatuhTempo,
                null,
                0,
                StatusPeminjaman.DIPINJAM);

        Peminjaman tersimpan = peminjamanDao.tambah(baru);
        bukuDao.ubah(buku.denganStok(buku.stok() - 1));

        LOG.info(() -> "Peminjaman " + tersimpan.id() + ": " + anggota.npm()
                + " meminjam " + buku.kode());
        return tersimpan;
    }

    /** Mengembalikan buku dan menghitung denda jika terlambat. */
    public Peminjaman kembalikan(int idPeminjaman, LocalDate tanggalKembali)
            throws AturanPeminjamanException {
        Peminjaman p = peminjamanDao.cariId(idPeminjaman);
        if (p == null) {
            throw new AturanPeminjamanException("Data peminjaman tidak ditemukan.");
        }

        if (p.status() == StatusPeminjaman.KEMBALI) {
            throw new AturanPeminjamanException("Buku sudah dikembalikan sebelumnya.");
        }

        if (tanggalKembali.isBefore(p.tanggalPinjam())) {
            throw new AturanPeminjamanException(
                    "Tanggal kembali tidak boleh sebelum tanggal pinjam.");
        }

        long terlambat = ChronoUnit.DAYS.between(p.jatuhTempo(), tanggalKembali);
        int denda = terlambat > 0 ? (int) (terlambat * DENDA_PER_HARI) : 0;

        Peminjaman selesai = new Peminjaman(
                p.id(),
                p.idAnggota(),
                p.idBuku(),
                p.tanggalPinjam(),
                p.jatuhTempo(),
                tanggalKembali,
                denda,
                StatusPeminjaman.KEMBALI);

        peminjamanDao.ubah(selesai);

        Buku buku = bukuDao.cariId(p.idBuku());
        if (buku != null) {
            bukuDao.ubah(buku.denganStok(buku.stok() + 1));
        }

        LOG.info(() -> "Peminjaman " + p.id() + " selesai, denda " + denda);
        return selesai;
    }

    /** Memperpanjang jatuh tempo peminjaman selama 7 hari. */
    public Peminjaman perpanjang(int idPeminjaman) throws AturanPeminjamanException {
        Peminjaman p = peminjamanDao.cariId(idPeminjaman);
        if (p == null) {
            throw new AturanPeminjamanException("Data peminjaman tidak ditemukan.");
        }

        if (p.status() == StatusPeminjaman.KEMBALI) {
            throw new AturanPeminjamanException(
                    "Peminjaman yang sudah dikembalikan tidak dapat diperpanjang.");
        }

        LocalDate jatuhTempoBaru = p.jatuhTempo().plusDays(LAMA_PINJAM_HARI);
        Peminjaman diperpanjang = new Peminjaman(
                p.id(),
                p.idAnggota(),
                p.idBuku(),
                p.tanggalPinjam(),
                jatuhTempoBaru,
                null,
                0,
                StatusPeminjaman.DIPINJAM);

        peminjamanDao.ubah(diperpanjang);
        LOG.info(() -> "Peminjaman " + p.id() + " diperpanjang sampai " + jatuhTempoBaru);
        return diperpanjang;
    }
}
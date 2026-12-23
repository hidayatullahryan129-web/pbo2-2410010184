package id.ac.uniska.pbo2.siperpus.service;

import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.memori.AnggotaDaoMemori;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.memori.BukuDaoMemori;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.memori.PeminjamanDaoMemori;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Anggota;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Buku;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Peminjaman;
import id.ac.uniska.pbo2.p10.mvc.siperpus.service.AturanPeminjamanException;
import id.ac.uniska.pbo2.p10.mvc.siperpus.service.PeminjamanService;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PerpanjanganTest {

    private BukuDaoMemori bukuDao;
    private AnggotaDaoMemori anggotaDao;
    private PeminjamanDaoMemori peminjamanDao;
    private PeminjamanService service;
    private Peminjaman peminjaman;

    @BeforeEach
    void siapkan() throws AturanPeminjamanException {
        bukuDao = new BukuDaoMemori();
        anggotaDao = new AnggotaDaoMemori();
        peminjamanDao = new PeminjamanDaoMemori();
        service = new PeminjamanService(bukuDao, anggotaDao, peminjamanDao);

        Anggota anggota = anggotaDao.tambah(
                new Anggota(0, "2410010184", "M Ryan Hidayatullah", "Informatika", null));
        Buku buku = bukuDao.tambah(
                new Buku(0, "B01", "Pemrograman Berorientasi Objek", "Pengarang", 2026, 3));
        peminjaman = service.pinjam(anggota.id(), buku.id(), LocalDate.of(2026, 12, 1));
    }

    @Test
    void perpanjangMenambahTujuhHari() throws AturanPeminjamanException {
        LocalDate jatuhTempoAwal = peminjaman.jatuhTempo();
        Peminjaman hasil = service.perpanjang(peminjaman.id());

        assertEquals(jatuhTempoAwal.plusDays(PeminjamanService.LAMA_PINJAM_HARI), hasil.jatuhTempo());
    }

    @Test
    void perpanjangYangSudahKembaliGagal() throws AturanPeminjamanException {
        service.kembalikan(peminjaman.id(), LocalDate.of(2026, 12, 3));

        assertThrows(
                AturanPeminjamanException.class,
                () -> service.perpanjang(peminjaman.id()));
    }

    @Test
    void perpanjangIdTidakDitemukanGagal() {
        assertThrows(
                AturanPeminjamanException.class,
                () -> service.perpanjang(999));
    }
}
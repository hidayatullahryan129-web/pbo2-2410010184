package id.ac.uniska.pbo2.siperpus.service;

import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.memori.AnggotaDaoMemori;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.memori.BukuDaoMemori;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.memori.PeminjamanDaoMemori;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Anggota;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Buku;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Peminjaman;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.StatusPeminjaman;
import id.ac.uniska.pbo2.p10.mvc.siperpus.service.AturanPeminjamanException;
import id.ac.uniska.pbo2.p10.mvc.siperpus.service.PeminjamanService;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PeminjamanServiceTest {

    private BukuDaoMemori bukuDao;
    private AnggotaDaoMemori anggotaDao;
    private PeminjamanDaoMemori peminjamanDao;
    private PeminjamanService service;
    private Anggota anggota;

    @BeforeEach
    void siapkan() {
        bukuDao = new BukuDaoMemori();
        anggotaDao = new AnggotaDaoMemori();
        peminjamanDao = new PeminjamanDaoMemori();
        service = new PeminjamanService(bukuDao, anggotaDao, peminjamanDao);

        anggota = anggotaDao.tambah(new Anggota(0, "2410010184", "M Ryan Hidayatullah", "Informatika", null));
    }

    private Buku tambahBuku(String kode, String judul, int stok) {
        return bukuDao.tambah(new Buku(0, kode, judul, "Pengarang", 2026, stok));
    }

    @Test
    void pinjamBerhasilMengurangiStok() throws AturanPeminjamanException {
        Buku b = tambahBuku("B01", "Java Dasar", 2);
        LocalDate tgl = LocalDate.of(2026, 12, 1);

        Peminjaman p = service.pinjam(anggota.id(), b.id(), tgl);

        assertNotNull(p);
        assertEquals(StatusPeminjaman.DIPINJAM, p.status());
        assertEquals(tgl.plusDays(PeminjamanService.LAMA_PINJAM_HARI), p.jatuhTempo());
        assertEquals(1, bukuDao.cariId(b.id()).stok());
    }

    @Test
    void pinjamBukuStokHabisGagal() {
        Buku b = tambahBuku("B02", "PBO Lanjut", 0);
        LocalDate tgl = LocalDate.of(2026, 12, 1);

        AturanPeminjamanException ex = assertThrows(
                AturanPeminjamanException.class,
                () -> service.pinjam(anggota.id(), b.id(), tgl));

        assertTrue(ex.getMessage().toLowerCase().contains("stok"));
    }

    @Test
    void pinjamMelebihiBatasMaksimalGagal() throws AturanPeminjamanException {
        LocalDate tgl = LocalDate.of(2026, 12, 1);
        for (int i = 1; i <= PeminjamanService.MAKS_PINJAM; i++) {
            Buku b = tambahBuku("BK" + i, "Buku " + i, 5);
            service.pinjam(anggota.id(), b.id(), tgl);
        }

        Buku bukuKeempat = tambahBuku("BK4", "Buku 4", 5);
        assertThrows(
                AturanPeminjamanException.class,
                () -> service.pinjam(anggota.id(), bukuKeempat.id(), tgl));
    }

    @Test
    void kembalikanTepatWaktuDendaNol() throws AturanPeminjamanException {
        Buku b = tambahBuku("B03", "Basis Data", 1);
        LocalDate tglPinjam = LocalDate.of(2026, 12, 1);
        Peminjaman p = service.pinjam(anggota.id(), b.id(), tglPinjam);

        Peminjaman selesai = service.kembalikan(p.id(), tglPinjam.plusDays(5));

        assertEquals(StatusPeminjaman.KEMBALI, selesai.status());
        assertEquals(0, selesai.denda());
        assertEquals(1, bukuDao.cariId(b.id()).stok());
    }

    @Test
    void kembalikanTerlambatMenghitungDenda() throws AturanPeminjamanException {
        Buku b = tambahBuku("B04", "Struktur Data", 1);
        LocalDate tglPinjam = LocalDate.of(2026, 12, 1);
        Peminjaman p = service.pinjam(anggota.id(), b.id(), tglPinjam);

        LocalDate tglKembali = p.jatuhTempo().plusDays(3);
        Peminjaman selesai = service.kembalikan(p.id(), tglKembali);

        assertEquals(3 * PeminjamanService.DENDA_PER_HARI, selesai.denda());
    }

    @Test
    void kembalikanDuaKaliGagal() throws AturanPeminjamanException {
        Buku b = tambahBuku("B05", "Jaringan Komputer", 1);
        LocalDate tglPinjam = LocalDate.of(2026, 12, 1);
        Peminjaman p = service.pinjam(anggota.id(), b.id(), tglPinjam);
        service.kembalikan(p.id(), tglPinjam.plusDays(2));

        assertThrows(
                AturanPeminjamanException.class,
                () -> service.kembalikan(p.id(), tglPinjam.plusDays(3)));
    }
}
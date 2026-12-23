package id.ac.uniska.pbo2.p10.mvc.siperpus;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.p10.mvc.siperpus.controller.BukuController;
import id.ac.uniska.pbo2.p10.mvc.siperpus.controller.LaporanController;
import id.ac.uniska.pbo2.p10.mvc.siperpus.controller.PeminjamanController;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.LaporanDao;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.jdbc.AnggotaDaoJdbc;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.jdbc.BukuDaoJdbc;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.jdbc.LaporanDaoJdbc;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.jdbc.PeminjamanDaoJdbc;
import id.ac.uniska.pbo2.p10.mvc.siperpus.service.PeminjamanService;
import id.ac.uniska.pbo2.p10.mvc.siperpus.view.JendelaUtama;
import id.ac.uniska.pbo2.p10.mvc.siperpus.view.PanelBuku;
import id.ac.uniska.pbo2.p10.mvc.siperpus.view.PanelLaporan;
import id.ac.uniska.pbo2.p10.mvc.siperpus.view.PanelPeminjaman;
import javax.swing.SwingUtilities;

public class AplikasiSiPerpus {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> bukaJendelaUtama("SiPerpus - Sistem Informasi Perpustakaan"));
    }

    static void bukaJendelaUtama(String judul) {
        // 1. Inisialisasi DAO & Service
        BukuDao bukuDao = new BukuDaoJdbc();
        AnggotaDao anggotaDao = new AnggotaDaoJdbc();
        PeminjamanDao peminjamanDao = new PeminjamanDaoJdbc();
        LaporanDao laporanDao = new LaporanDaoJdbc();

        PeminjamanService service = new PeminjamanService(bukuDao, anggotaDao, peminjamanDao);

        // 2. Inisialisasi Panel (View)
        PanelBuku panelBuku = new PanelBuku();
        PanelPeminjaman panelPeminjaman = new PanelPeminjaman();
        PanelLaporan panelLaporan = new PanelLaporan();

        // 3. Inisialisasi Controller
        BukuController bukuController = new BukuController(bukuDao, panelBuku);
        PeminjamanController peminjamanController = new PeminjamanController(
                service, anggotaDao, bukuDao, laporanDao, panelPeminjaman);
        LaporanController laporanController = new LaporanController(laporanDao, panelLaporan);

        // 4. Pasang ke Jendela Utama
        JendelaUtama jendela = new JendelaUtama();
        jendela.setTitle(judul);
        jendela.tambahHalaman("Buku", panelBuku, () -> {});
        jendela.tambahHalaman("Peminjaman", panelPeminjaman, peminjamanController::segarkan);
        jendela.tambahHalaman("Laporan", panelLaporan, laporanController::segarkan);
        jendela.setVisible(true);
    }
}
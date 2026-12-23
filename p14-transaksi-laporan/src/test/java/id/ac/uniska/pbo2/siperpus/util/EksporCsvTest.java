package id.ac.uniska.pbo2.siperpus.util;

import id.ac.uniska.pbo2.siperpus.util.EksporCsv;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.table.DefaultTableModel;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

public class EksporCsvTest {

    @TempDir
    Path tempDir;

    @Test
    void simpanMenulisHeaderDanDataDenganBom() throws IOException {
        DefaultTableModel model = new DefaultTableModel(
                new Object[][]{
                    {"B01", "Java Dasar", 3},
                    {"B02", "Pemrograman; Lanjut", 1}
                },
                new Object[]{"Kode", "Judul", "Stok"}
        );

        Path tujuan = tempDir.resolve("laporan.csv");
        EksporCsv.simpan(model, tujuan);

        String isi = Files.readString(tujuan, StandardCharsets.UTF_8);
        assertTrue(isi.startsWith("\uFEFF"), "Harus diawali BOM UTF-8");
        assertTrue(isi.contains("Kode;Judul;Stok"));
        assertTrue(isi.contains("B01;Java Dasar;3"));
        assertTrue(isi.contains("B02;\"Pemrograman; Lanjut\";1"));
    }

    @Test
    void simpanMenanganiNilaiNullDanTandaKutip() throws IOException {
        DefaultTableModel model = new DefaultTableModel(
                new Object[][]{
                    {"B03", "Buku \"Keren\"", null}
                },
                new Object[]{"Kode", "Judul", "Catatan"}
        );

        Path tujuan = tempDir.resolve("kutip.csv");
        EksporCsv.simpan(model, tujuan);

        String isi = Files.readString(tujuan, StandardCharsets.UTF_8);
        assertTrue(isi.contains("B03;\"Buku \"\"Keren\"\"\";"));
    }
}
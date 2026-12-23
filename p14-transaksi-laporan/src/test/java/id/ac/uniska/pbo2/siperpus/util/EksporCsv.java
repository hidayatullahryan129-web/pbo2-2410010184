package id.ac.uniska.pbo2.siperpus.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.TableModel;

/** Menyimpan isi TableModel ke file CSV yang dapat dibuka dengan Excel. */
public final class EksporCsv {

    /** Excel dengan pengaturan wilayah Indonesia memakai titik koma sebagai pemisah kolom. */
    static final String PEMISAH = ";";

    /** Penanda UTF-8 di awal file agar huruf dibaca dengan benar oleh Excel. */
    private static final String BOM = "\uFEFF";

    private EksporCsv() {
        // Kelas utilitas, tidak perlu dibuat objeknya.
    }

    /** Menulis header dan seluruh baris TableModel ke file CSV. */
    public static void simpan(TableModel model, Path tujuan) throws IOException {
        List<String> baris = new ArrayList<>();

        // Baris header
        List<String> header = new ArrayList<>();
        for (int kol = 0; kol < model.getColumnCount(); kol++) {
            header.add(amankan(model.getColumnName(kol)));
        }
        baris.add(String.join(PEMISAH, header));

        // Baris data
        for (int brs = 0; brs < model.getRowCount(); brs++) {
            List<String> nilaiKolom = new ArrayList<>();
            for (int kol = 0; kol < model.getColumnCount(); kol++) {
                Object nilai = model.getValueAt(brs, kol);
                nilaiKolom.add(amankan(nilai == null ? "" : nilai.toString()));
            }
            baris.add(String.join(PEMISAH, nilaiKolom));
        }

        String konten = BOM + String.join(System.lineSeparator(), baris);
        Files.writeString(tujuan, konten, StandardCharsets.UTF_8);
    }

    /** Membungkus teks dengan tanda kutip jika mengandung pemisah, kutip, atau baris baru. */
    static String amankan(String teks) {
        if (teks == null) {
            return "";
        }
        boolean perluKutip = teks.contains(PEMISAH)
                || teks.contains("\"")
                || teks.contains("\n")
                || teks.contains("\r");
        if (perluKutip) {
            return "\"" + teks.replace("\"", "\"\"") + "\"";
        }
        return teks;
    }
}
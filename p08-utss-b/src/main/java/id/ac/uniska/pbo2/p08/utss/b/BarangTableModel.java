package id.ac.uniska.pbo2.p08.utss.b;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.table.AbstractTableModel;

public class BarangTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {
        "Nama Barang",
        "Kategori",
        "Harga",
        "Jumlah",
        "Subtotal"
    };

    private static final long BATAS_DISKON = 100000;

    private final List<Barang> daftar = new ArrayList<>();

    @Override
    public int getRowCount() {
        return daftar.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int kolom) {
        return KOLOM[kolom];
    }

    @Override
    public Object getValueAt(int baris, int kolom) {

        Barang b = daftar.get(baris);

        switch (kolom) {
            case 0:
                return b.getNama();

            case 1:
                return b.getKategori();

            case 2:
                return formatRupiah(b.getHarga());

            case 3:
                return b.getJumlah();

            case 4:
                return formatRupiah(b.getSubtotal());

            default:
                return null;
        }
    }

    public void tambahBarang(Barang barang) {
        daftar.add(barang);
        int baris = daftar.size() - 1;
        fireTableRowsInserted(baris, baris);
    }

    public void hapusBarang(int baris) {
        if (baris >= 0 && baris < daftar.size()) {
            daftar.remove(baris);
            fireTableRowsDeleted(baris, baris);
        }
    }

    public void hapusSemua() {
        int jumlah = daftar.size();

        if (jumlah > 0) {
            daftar.clear();
            fireTableRowsDeleted(0, jumlah - 1);
        }
    }

    public long hitungSubtotal() {
        long total = 0;

        for (Barang b : daftar) {
            total += b.getSubtotal();
        }

        return total;
    }

    public long hitungDiskon() {
        if (hitungSubtotal() >= BATAS_DISKON) {
            return 10000;
        }

        return 0;
    }

    public long hitungTotal() {
        return hitungSubtotal() - hitungDiskon();
    }

    public static String formatRupiah(long angka) {
        NumberFormat format = NumberFormat.getCurrencyInstance(
                new Locale("id", "ID")
        );

        format.setMaximumFractionDigits(0);
        format.setMinimumFractionDigits(0);

        return format.format(angka);
    }
}
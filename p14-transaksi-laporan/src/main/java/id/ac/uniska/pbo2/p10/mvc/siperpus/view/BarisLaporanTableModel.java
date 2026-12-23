package id.ac.uniska.pbo2.p10.mvc.siperpus.view;

import id.ac.uniska.pbo2.p10.mvc.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.p10.mvc.siperpus.util.Format;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Model tabel untuk daftar peminjaman pada halaman Peminjaman dan Laporan. */
public class BarisLaporanTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {
        "No", "NPM", "Nama", "Kode", "Judul", "Tgl Pinjam", "Jatuh Tempo", "Tgl Kembali", "Denda", "Status"
    };

    private List<BarisLaporan> data = new ArrayList<>();
    private LocalDate acuan = LocalDate.now();

    public void setData(List<BarisLaporan> data, LocalDate acuan) {
        this.data = new ArrayList<>(data);
        this.acuan = acuan;
        fireTableDataChanged();
    }

    public BarisLaporan getBaris(int row) {
        return data.get(row);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int column) {
        return KOLOM[column];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case 0 -> Integer.class;
            case 8 -> Long.class;
            default -> String.class;
        };
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        BarisLaporan b = data.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> b.idPeminjaman();
            case 1 -> b.npm();
            case 2 -> b.namaAnggota();
            case 3 -> b.kodeBuku();
            case 4 -> b.judulBuku();
            case 5 -> Format.tanggal(b.tanggalPinjam());
            case 6 -> Format.tanggal(b.jatuhTempo());
            case 7 -> Format.tanggal(b.tanggalKembali());
            case 8 -> b.denda();
            case 9 -> b.status(acuan);
            default -> "";
        };
    }
}
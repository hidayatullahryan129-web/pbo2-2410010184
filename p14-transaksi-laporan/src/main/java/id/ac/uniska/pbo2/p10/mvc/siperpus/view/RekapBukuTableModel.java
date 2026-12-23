package id.ac.uniska.pbo2.p10.mvc.siperpus.view;

import id.ac.uniska.pbo2.p10.mvc.siperpus.model.RekapBuku;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Model tabel untuk rekap jumlah peminjaman per buku. */
public class RekapBukuTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {"Kode", "Judul", "Jumlah Dipinjam"};
    private List<RekapBuku> data = new ArrayList<>();

    public void setData(List<RekapBuku> data) {
        this.data = new ArrayList<>(data);
        fireTableDataChanged();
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
        return columnIndex == 2 ? Integer.class : String.class;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        RekapBuku r = data.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> r.kode();
            case 1 -> r.judul();
            default -> "";
        };
    }
}
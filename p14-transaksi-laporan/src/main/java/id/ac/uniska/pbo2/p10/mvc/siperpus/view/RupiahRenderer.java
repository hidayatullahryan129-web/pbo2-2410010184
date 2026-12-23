package id.ac.uniska.pbo2.p10.mvc.siperpus.view;

import id.ac.uniska.pbo2.p10.mvc.siperpus.util.Format;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

/** Menampilkan angka Long di JTable sebagai format rupiah rata kanan. */
public class RupiahRenderer extends DefaultTableCellRenderer {

    public RupiahRenderer() {
        setHorizontalAlignment(SwingConstants.RIGHT);
    }

    @Override
    protected void setValue(Object value) {
        if (value instanceof Number n) {
            setText(Format.rupiah(n.longValue()));
        } else {
            super.setValue(value);
        }
    }
}
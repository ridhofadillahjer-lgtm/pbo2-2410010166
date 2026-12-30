package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.util.Format;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

/** Menampilkan angka bertipe Long sebagai rupiah, rata kanan, tanpa mengubah nilai di model. */
public class RupiahRenderer extends DefaultTableCellRenderer {

    public RupiahRenderer() {
        setHorizontalAlignment(SwingConstants.RIGHT);
    }

    @Override
    protected void setValue(Object nilai) {
        setText(nilai instanceof Long angka ? Format.rupiah(angka) : "");
    }
}

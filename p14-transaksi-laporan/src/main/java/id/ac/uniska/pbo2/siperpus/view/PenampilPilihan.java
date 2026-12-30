package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

/** Teks pilihan pada Combo Box anggota dan buku. */
public class PenampilPilihan extends DefaultListCellRenderer {

    @Override
    public Component getListCellRendererComponent(JList<?> list, Object nilai, int indeks,
            boolean dipilih, boolean fokus) {
        String teks;
        if (nilai instanceof Anggota a) {
            teks = a.npm() + " - " + a.nama();
        } else if (nilai instanceof Buku b) {
            teks = b.kode() + " - " + b.judul() + " (stok " + b.stok() + ")";
        } else {
            teks = nilai == null ? "" : nilai.toString();
        }
        return super.getListCellRendererComponent(list, teks, indeks, dipilih, fokus);
    }
}

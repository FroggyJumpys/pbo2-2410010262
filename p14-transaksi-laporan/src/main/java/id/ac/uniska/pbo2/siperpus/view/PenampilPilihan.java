package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

/** Menampilkan Anggota dan Buku secara ringkas pada JComboBox. */
class PenampilPilihan extends DefaultListCellRenderer {

    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index,
            boolean isSelected, boolean cellHasFocus) {
        if (value instanceof Anggota a) {
            value = a.npm() + "  " + a.nama();
        } else if (value instanceof Buku b) {
            value = b.kode() + "  " + b.judul() + " (stok " + b.stok() + ")";
        }
        return super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
    }
}

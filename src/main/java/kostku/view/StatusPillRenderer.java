package kostku.view;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

/** Menampilkan status sebagai "pill" berwarna: Selesai (hijau), Menunggu (oranye), Ditolak (merah). */
public class StatusPillRenderer extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
        JLabel l = (JLabel) super.getTableCellRendererComponent(t, v, sel, foc, r, c);
        l.setHorizontalAlignment(SwingConstants.LEFT);
        String s = v == null ? "" : v.toString();
        if (sel) {
            return l;
        }
        l.setOpaque(true);
        if ("Selesai".equalsIgnoreCase(s)) {
            l.setBackground(new Color(209, 250, 229)); l.setForeground(new Color(4, 120, 87));
        } else if ("Menunggu".equalsIgnoreCase(s)) {
            l.setBackground(new Color(255, 237, 213)); l.setForeground(new Color(194, 65, 12));
        } else if ("Ditolak".equalsIgnoreCase(s)) {
            l.setBackground(new Color(254, 226, 226)); l.setForeground(new Color(185, 28, 28));
        }
        return l;
    }
}

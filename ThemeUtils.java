import javax.swing.*;
import java.awt.*;

public class ThemeUtils {

    public static Color bgDark = new Color(10, 20, 45);       // Dark blue
    public static Color panelDark = new Color(18, 28, 60);    // Slightly lighter
    public static Color neonRed = new Color(255, 60, 60);     // Neon red

    // Neon Button Factory
    public static JButton neonButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(bgDark);
        b.setForeground(neonRed);
        b.setFont(new Font("Segoe UI", Font.BOLD, 16));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(neonRed, 2));

        // Glow Effect
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                b.setBorder(BorderFactory.createLineBorder(Color.white, 3));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                b.setBorder(BorderFactory.createLineBorder(neonRed, 2));
            }
        });
        return b;
    }

    // Styled Panel
    public static JPanel panel(int w, int h) {
        JPanel p = new JPanel();
        p.setPreferredSize(new Dimension(w, h));
        p.setBackground(panelDark);
        p.setLayout(null);
        return p;
    }

    // Styled Label
    public static JLabel label(String text, int size) {
        JLabel l = new JLabel(text);
        l.setForeground(Color.white);
        l.setFont(new Font("Segoe UI", Font.BOLD, size));
        return l;
    }

    // Styled TextField
    public static JTextField textField() {
        JTextField tf = new JTextField();
        tf.setBackground(bgDark);
        tf.setForeground(Color.white);
        tf.setCaretColor(Color.white);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        tf.setBorder(BorderFactory.createLineBorder(neonRed, 2));
        return tf;
    }

    // Styled PasswordField
    public static JPasswordField passField() {
        JPasswordField pf = new JPasswordField();
        pf.setBackground(bgDark);
        pf.setForeground(Color.white);
        pf.setCaretColor(Color.white);
        pf.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        pf.setBorder(BorderFactory.createLineBorder(neonRed, 2));
        return pf;
    }
}

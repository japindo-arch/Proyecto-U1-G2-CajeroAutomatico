package View;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.plaf.ComponentUI;
import javax.swing.plaf.basic.BasicButtonUI;

/** Dibuja los JButton como teclas de cajero: redondeadas y con relieve al presionar. */
public class BotonCajero extends BasicButtonUI {

    public static ComponentUI createUI(JComponent c) {
        return new BotonCajero();
    }

    @Override
    public void installUI(JComponent c) {
        super.installUI(c);
        AbstractButton b = (AbstractButton) c;
        b.setOpaque(false);
        b.setRolloverEnabled(true);
        b.setBorder(BorderFactory.createEmptyBorder());
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    @Override
    public void paint(Graphics g, JComponent c) {
        AbstractButton b = (AbstractButton) c;
        int ancho = c.getWidth();
        int alto = c.getHeight();
        boolean presionado = b.getModel().isArmed() && b.getModel().isPressed();

        Color base = b.isEnabled() ? c.getBackground() : new Color(150, 158, 162);
        if (b.isEnabled() && b.getModel().isRollover()) {
            base = mezclar(base, Color.WHITE, 0.12);
        }

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(mezclar(base, Color.BLACK, 0.30));          // borde inferior de la tecla
        g2.fillRoundRect(0, 3, ancho, alto - 3, 12, 12);
        g2.translate(0, presionado ? 3 : 0);                    // al presionar, la tecla baja
        g2.setColor(base);
        g2.fillRoundRect(0, 0, ancho, alto - 3, 12, 12);
        super.paint(g2, c);                                     // escribe el texto
        g2.dispose();
    }

    private static Color mezclar(Color a, Color b, double t) {
        return new Color((int) (a.getRed() + (b.getRed() - a.getRed()) * t),
                         (int) (a.getGreen() + (b.getGreen() - a.getGreen()) * t),
                         (int) (a.getBlue() + (b.getBlue() - a.getBlue()) * t));
    }
}

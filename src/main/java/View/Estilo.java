package View;

import java.awt.Color;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.UIManager;
import javax.swing.border.Border;

/** Apariencia general: se aplica una sola vez, al iniciar el programa. */
public class Estilo {

    public static void aplicar() {
        Border linea = BorderFactory.createLineBorder(new Color(176, 186, 191));
        Border campo = BorderFactory.createCompoundBorder(linea, BorderFactory.createEmptyBorder(2, 10, 2, 10));

        UIManager.put("ButtonUI", BotonCajero.class.getName());
        UIManager.put(BotonCajero.class.getName(), BotonCajero.class);
        UIManager.put("TextField.border", campo);
        UIManager.put("PasswordField.border", campo);
        UIManager.put("TextArea.margin", new Insets(8, 10, 8, 10));
        UIManager.put("ScrollPane.border", linea);
        UIManager.put("ProgressBar.border", BorderFactory.createEmptyBorder());
        UIManager.put("Table.gridColor", new Color(226, 230, 233));
    }
}

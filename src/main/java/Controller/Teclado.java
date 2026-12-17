package Controller;

import java.util.function.Supplier;
import javax.swing.JButton;
import javax.swing.text.JTextComponent;

/** Conecta los botones 0-9 y BORRAR con el campo de texto que se está usando. */
public class Teclado {

    public static void conectar(Supplier<JTextComponent> campo, JButton borrar, JButton... numeros) {
        for (JButton b : numeros) {
            b.addActionListener(e -> campo.get().replaceSelection(b.getText()));
        }
        borrar.addActionListener(e -> campo.get().setText(""));
    }
}

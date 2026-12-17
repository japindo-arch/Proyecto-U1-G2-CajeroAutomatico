package Controller;

import Model.Cajero;
import Model.Ejercicio;
import Model.Formulas;
import View.VistaLogin;
import View.VistaMenu;
import View.VistaSeguridad;
import java.util.Locale;

public class ControladorLogin {

    private static final int INTENTOS = 3;      // intentos antes del bloqueo

    private static final long TOTAL_PIN = Formulas.variacionRepeticion(10, 4);    // n(Ω) = 10 000

    private final Cajero modelo;
    private final VistaLogin vista;

    public ControladorLogin(Cajero modelo, VistaLogin vista) {
        this.modelo = modelo;
        this.vista = vista;
        vista.btnIngresar.addActionListener(e -> ingresar());
        vista.btnCancelar.addActionListener(e -> System.exit(0));
        vista.btnSeguridad.addActionListener(e -> {
            vista.setVisible(false);
            new ControladorSeguridad(new VistaSeguridad(), vista).mostrar();
        });
        // Los números van al PIN si el cursor está ahí; si no, a la cuenta
        Teclado.conectar(() -> vista.txtPin.isFocusOwner() ? vista.txtPin : vista.txtCuenta,
                vista.btnBorrar, vista.btn0, vista.btn1, vista.btn2, vista.btn3, vista.btn4,
                vista.btn5, vista.btn6, vista.btn7, vista.btn8, vista.btn9);
        vista.txtCuenta.addActionListener(e -> vista.txtPin.requestFocusInWindow());
        vista.txtPin.addActionListener(e -> ingresar());
        vista.txtResolucion.setContentType("text/html");
        vista.txtResolucion.setText(Ejercicio.intentos(0));
        mostrarProbabilidad();
    }

    // P(A) = n(A) / n(Ω)   y   P(no A) = 1 - P(A)
    private void mostrarProbabilidad() {
        double p = Formulas.laplace(INTENTOS, TOTAL_PIN);
        vista.lblProbabilidad.setText(String.format(Locale.US, "%.2f %%", p * 100));
        vista.lblEspacio.setText("n(Ω) = VR(10,4) = 10⁴ = " + TOTAL_PIN);
        vista.lblEvento.setText("P(adivinar) = " + INTENTOS + " / " + TOTAL_PIN + " = " + texto(p));
        vista.lblComplemento.setText("P(no adivinar) = 1 − " + texto(p) + " = " + texto(Formulas.complemento(p)));
    }

    private void ingresar() {
        String cuenta = vista.txtCuenta.getText().trim();
        String pin = new String(vista.txtPin.getPassword());

        boolean ok = modelo.ingresar(cuenta, pin);
        vista.lblMensaje.setText(modelo.getMensaje());
        vista.txtResolucion.setText(Ejercicio.intentos(modelo.getFallidos()));
        vista.txtResolucion.setCaretPosition(0);
        vista.txtPin.setText("");

        if (ok) {
            vista.setVisible(false);
            new ControladorMenu(modelo, new VistaMenu(), vista).mostrar();
        }
    }

    private static String texto(double p) {
        return String.format(Locale.US, "%.4f", p);
    }
}

package Controller;

import Model.Cajero;
import Model.Ejercicio;
import View.VistaDeposito;

public class ControladorDeposito {

    private final Cajero modelo;
    private final VistaDeposito vista;
    private final ControladorMenu menu;

    public ControladorDeposito(Cajero modelo, VistaDeposito vista, ControladorMenu menu) {
        this.modelo = modelo;
        this.vista = vista;
        this.menu = menu;
        vista.btnDepositar.addActionListener(e -> depositar());
        vista.txtMonto.addActionListener(e -> depositar());
        vista.btnVolver.addActionListener(e -> volver());
        vista.btnCancelar.addActionListener(e -> volver());
        vista.btnRapido20.addActionListener(e -> vista.txtMonto.setText("20"));
        vista.btnRapido50.addActionListener(e -> vista.txtMonto.setText("50"));
        vista.btnRapido100.addActionListener(e -> vista.txtMonto.setText("100"));
        vista.btnRapido200.addActionListener(e -> vista.txtMonto.setText("200"));
        Teclado.conectar(() -> vista.txtMonto, vista.btnBorrar,
                vista.btn0, vista.btn1, vista.btn2, vista.btn3, vista.btn4,
                vista.btn5, vista.btn6, vista.btn7, vista.btn8, vista.btn9);
        vista.txtResolucion.setContentType("text/html");
        mostrar(Ejercicio.aviso("Aquí aparecerá un ejercicio con su depósito",
                "Haga un depósito para analizar el número de su comprobante."));
    }

    private void depositar() {
        modelo.depositar(vista.txtMonto.getText());
        vista.lblMensaje.setText("<html>" + modelo.getMensaje() + "</html>");
        mostrar(modelo.getEjercicio());
    }

    private void mostrar(Ejercicio ej) {
        vista.lblPregunta.setText(ej.pregunta);
        vista.txtResolucion.setText(ej.resolucion);
        vista.txtResolucion.setCaretPosition(0);
    }

    public void mostrar() {
        vista.setVisible(true);
    }

    private void volver() {
        vista.dispose();
        menu.mostrar();
    }
}

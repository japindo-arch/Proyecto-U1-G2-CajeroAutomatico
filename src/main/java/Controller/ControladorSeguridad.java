package Controller;

import Model.Ejercicio;
import Model.Formulas;
import View.VistaSeguridad;
import javax.swing.JFrame;
import javax.swing.Timer;

public class ControladorSeguridad {

    private static final int INTENTOS = 3;
    private static final int LADRONES = 100000;
    private static final int GRUPO = 2000;      // ladrones simulados en cada paso de la animación

    private final VistaSeguridad vista;
    private final JFrame anterior;              // ventana a la que se regresa
    private final Timer reloj;
    private int simulados;
    private int aciertos;

    public ControladorSeguridad(VistaSeguridad vista, JFrame anterior) {
        this.vista = vista;
        this.anterior = anterior;
        this.reloj = new Timer(40, e -> avanzar());
        vista.txtResolucion.setContentType("text/html");
        vista.barSimulacion.setMaximum(LADRONES);
        vista.lblEsperado.setText("La fórmula predice: "
                + Math.round(LADRONES * Formulas.laplace(INTENTOS, Formulas.variacionRepeticion(10, 4))));

        vista.btnRepeticion.addActionListener(e -> mostrar(Ejercicio.pinConRepeticion()));
        vista.btnVariacion.addActionListener(e -> mostrar(Ejercicio.pinSinRepetir()));
        vista.btnCombinacion.addActionListener(e -> mostrar(Ejercicio.gruposDeTeclas()));
        vista.btnPermutacion.addActionListener(e -> mostrar(Ejercicio.ordenDeTeclas()));
        vista.btnLaplace.addActionListener(e -> mostrar(Ejercicio.adivinarPin(INTENTOS)));
        vista.btnSimular.addActionListener(e -> simular());
        vista.btnVolver.addActionListener(e -> volver());
        mostrar(Ejercicio.pinConRepeticion());
    }

    private void mostrar(Ejercicio ej) {
        vista.lblPregunta.setText(ej.pregunta);
        vista.lblResultado.setText(ej.resultado);
        vista.txtResolucion.setText(ej.resolucion);
        vista.txtResolucion.setCaretPosition(0);
    }

    private void simular() {
        simulados = 0;
        aciertos = 0;
        vista.btnSimular.setEnabled(false);
        reloj.start();
    }

    // Un paso de la animación
    private void avanzar() {
        aciertos += Formulas.simularRobos(GRUPO, INTENTOS);
        simulados += GRUPO;
        vista.lblAciertos.setText(String.valueOf(aciertos));
        vista.barSimulacion.setValue(simulados);
        if (simulados >= LADRONES) {
            reloj.stop();
            vista.btnSimular.setEnabled(true);
        }
    }

    public void mostrar() {
        vista.setVisible(true);
    }

    private void volver() {
        reloj.stop();
        vista.dispose();
        anterior.setVisible(true);
    }
}

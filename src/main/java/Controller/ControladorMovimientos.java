package Controller;

import Model.Cajero;
import Model.Ejercicio;
import Model.Movimiento;
import View.VistaMovimientos;
import javax.swing.table.DefaultTableModel;

public class ControladorMovimientos {

    private final Cajero modelo;
    private final VistaMovimientos vista;
    private final ControladorMenu menu;

    public ControladorMovimientos(Cajero modelo, VistaMovimientos vista, ControladorMenu menu) {
        this.modelo = modelo;
        this.vista = vista;
        this.menu = menu;
        vista.btnVolver.addActionListener(e -> volver());
    }

    public void mostrar() {
        DefaultTableModel tabla = new DefaultTableModel(
                new String[]{"Fecha", "Tipo", "Monto", "Estado", "Saldo"}, 0);
        for (Movimiento m : modelo.getMovimientos()) {
            tabla.addRow(new Object[]{
                m.getFecha(), m.getTipo(), Cajero.dinero(m.getMonto()),
                m.isAprobado() ? "APROBADO" : "RECHAZADO", Cajero.dinero(m.getSaldo())
            });
        }
        vista.tblMovimientos.setModel(tabla);
        vista.tblMovimientos.setDefaultEditor(Object.class, null);     // solo lectura
        vista.tblMovimientos.getColumnModel().getColumn(0).setPreferredWidth(130);
        vista.txtUnion.setContentType("text/html");
        vista.txtUnion.setText(modelo.unionHistorial());
        mostrarProbabilidad();
        vista.setVisible(true);
    }

    // Regla de Laplace con los movimientos de la sesión
    private void mostrarProbabilidad() {
        Ejercicio ej = modelo.probabilidadHistorial();
        int rechazados = 0;
        for (Movimiento m : modelo.getMovimientos()) {
            if (!m.isAprobado()) rechazados++;
        }
        vista.lblPorcentaje.setText(ej.resultado);
        vista.barRechazados.setMaximum(Math.max(1, modelo.getMovimientos().size()));
        vista.barRechazados.setValue(rechazados);
        vista.lblConteo.setText(rechazados + " rechazados de " + modelo.getMovimientos().size());
        vista.txtResolucion.setContentType("text/html");
        vista.txtResolucion.setText(ej.resolucion);
        vista.txtResolucion.setCaretPosition(0);
    }

    private void volver() {
        vista.dispose();
        menu.mostrar();
    }
}

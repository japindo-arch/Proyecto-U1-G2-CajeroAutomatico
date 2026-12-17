package Model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Cajero {

    public static final double MAX_RETIRO = 500;
    public static final double MAX_DEPOSITO = 5000;

    private final Map<String, Cuenta> cuentas = new LinkedHashMap<>();
    private final List<Movimiento> movimientos = new ArrayList<>();
    private Cuenta sesion;
    private String mensaje = "";
    private int fallidos;            // PIN incorrectos de la última cuenta usada
    private Ejercicio ejercicio;     // problema resuelto con la última operación

    public Cajero() {
        // Cuentas de prueba (número / PIN)
        agregar(new Cuenta("1001", "Juan Pérez", "1234", 850));
        agregar(new Cuenta("1002", "María López", "4321", 2300));
    }

    private void agregar(Cuenta c) { cuentas.put(c.getNumero(), c); }

    public boolean ingresar(String numero, String pin) {
        Cuenta c = cuentas.get(numero);
        if (c == null) {
            fallidos = 0;
            mensaje = "La cuenta no existe";
            return false;
        }
        if (c.isBloqueada()) {
            fallidos = c.getIntentos();
            mensaje = "Cuenta bloqueada";
            return false;
        }
        if (!c.pinCorrecto(pin)) {
            c.fallarPin();
            fallidos = c.getIntentos();
            mensaje = c.isBloqueada() ? "PIN incorrecto. Cuenta BLOQUEADA"
                                      : "PIN incorrecto. Intentos: " + fallidos + " de 3";
            return false;
        }
        c.reiniciarIntentos();
        fallidos = 0;
        sesion = c;
        mensaje = "Bienvenido " + c.getTitular();
        return true;
    }

    public boolean retirar(String texto) {
        double monto = leerMonto(texto);
        mensaje = "";
        if (monto <= 0) mensaje = "Ingrese un monto válido, solo números.";
        else if (monto % 10 != 0) mensaje = "El monto debe ser múltiplo de 10.";
        else if (monto > MAX_RETIRO) mensaje = "Máximo " + dinero(MAX_RETIRO) + " por retiro.";
        else if (monto > sesion.getSaldo()) mensaje = "Saldo insuficiente.";

        boolean ok = mensaje.isEmpty();
        if (ok) {
            sesion.retirar(monto);
            ejercicio = Ejercicio.ordenDeBilletes(billetes((int) monto));
            mensaje = "Retire su dinero. Saldo: " + dinero(sesion.getSaldo());
        } else {
            ejercicio = Ejercicio.aviso("El retiro fue rechazado: no salieron billetes",
                    "Haga un retiro válido, por ejemplo $120, para ver el ejercicio.");
        }
        movimientos.add(new Movimiento("RETIRO", monto, ok, sesion.getSaldo()));
        return ok;
    }

    public boolean depositar(String texto) {
        double monto = leerMonto(texto);
        mensaje = "";
        if (monto <= 0) mensaje = "Ingrese un monto válido, solo números.";
        else if (monto > MAX_DEPOSITO) mensaje = "Máximo " + dinero(MAX_DEPOSITO) + " por depósito.";

        boolean ok = mensaje.isEmpty();
        if (ok) {
            sesion.depositar(monto);
            int comprobante = 10000 + (int) (Math.random() * 90000);    // 10000 a 99999
            ejercicio = Ejercicio.comprobante(comprobante);
            mensaje = "Depósito exitoso. Saldo: " + dinero(sesion.getSaldo()) + "<br>Comprobante N.º " + comprobante;
        } else {
            ejercicio = Ejercicio.aviso("El depósito fue rechazado: no hay comprobante",
                    "Haga un depósito válido, por ejemplo $50, para ver el ejercicio.");
        }
        movimientos.add(new Movimiento("DEPOSITO", monto, ok, sesion.getSaldo()));
        return ok;
    }

    // Devuelve 0 si el texto no es un número entero
    private static double leerMonto(String texto) {
        String t = texto.trim();
        return t.matches("[0-9]+") ? Double.parseDouble(t) : 0;
    }

    // Cantidad de billetes de 50, 20 y 10 que entrega el cajero
    public static int[] billetes(int monto) {
        int de50 = monto / 50;
        int resto = monto % 50;
        int de20 = resto / 20;
        int de10 = (resto % 20) / 10;
        return new int[]{de50, de20, de10};
    }

    // Probabilidad de movimientos rechazados, con el historial de la sesión
    public Ejercicio probabilidadHistorial() {
        int aprobados = 0;
        for (Movimiento m : movimientos) {
            if (m.isAprobado()) aprobados++;
        }
        return Ejercicio.historial(aprobados, movimientos.size() - aprobados);
    }

    // Unión de eventos: que el movimiento sea retiro o que sea rechazado
    public String unionHistorial() {
        int retiros = 0, rechazados = 0, ambos = 0;
        for (Movimiento m : movimientos) {
            boolean esRetiro = m.getTipo().equals("RETIRO");
            if (esRetiro) retiros++;
            if (!m.isAprobado()) rechazados++;
            if (esRetiro && !m.isAprobado()) ambos++;
        }
        return Ejercicio.union(movimientos.size(), retiros, rechazados, ambos);
    }

    // Texto con 2 decimales, ej. $850.00
    public static String dinero(double valor) {
        return String.format(Locale.US, "$%.2f", valor);
    }

    public void salir() {
        sesion = null;
        movimientos.clear();
    }

    public Cuenta getSesion() { return sesion; }
    public List<Movimiento> getMovimientos() { return movimientos; }
    public String getMensaje() { return mensaje; }
    public int getFallidos() { return fallidos; }
    public Ejercicio getEjercicio() { return ejercicio; }
}

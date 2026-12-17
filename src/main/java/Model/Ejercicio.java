package Model;

import java.util.Locale;

/**
 * Resuelve los problemas del cajero en 5 pasos, como en clase:
 * Paso | Desarrollo | ¿Por qué?
 */
public class Ejercicio {

    public final String pregunta;
    public final String resultado;
    public final String resolucion;      // tabla de los 5 pasos (HTML)

    private Ejercicio(String pregunta, String resultado, String[][] pasos) {
        this.pregunta = pregunta;
        this.resultado = resultado;
        this.resolucion = tabla(pasos);
    }

    // 1) VR(10,4): PIN con dígitos que pueden repetirse
    public static Ejercicio pinConRepeticion() {
        long vr = Formulas.variacionRepeticion(10, 4);
        return new Ejercicio("¿Cuántos PIN de 4 dígitos existen si se pueden repetir dígitos?", vr + " PIN",
            new String[][]{
                {"1. Preguntas", "• ¿Producto o suma?: Producto.<br>• ¿Importa el orden?: Sí (1234 ≠ 4321).<br>"
                    + "• ¿Se usan todos?: No (4 de 10 dígitos).<br>• ¿Se repiten?: Sí (1111 es válido).",
                    "Importa la posición y los dígitos pueden repetirse: es una <b>Variación con repetición</b>."},
                {"2. Datos", "n = 10 dígitos (0 al 9)<br>k = 4 posiciones del PIN",
                    "Cada posición tiene 10 opciones."},
                {"3. Fórmula", simbolo("VR", "n", "k") + " = n<sup>k</sup> &nbsp;→&nbsp; " + simbolo("VR", "10", "4"),
                    "Se usa VR cuando los elementos se repiten."},
                {"4. Procedimiento", simbolo("VR", "10", "4") + " = 10<sup>4</sup> = 10 · 10 · 10 · 10 = <b>" + vr + "</b>",
                    "Se resuelve la potencia."},
                {"5. Respuesta", "Existen <b>" + vr + "</b> PIN posibles para una tarjeta.",
                    "Es el espacio muestral del ejercicio 5."}
            });
    }

    // 2) V(10,4): PIN con los 4 dígitos distintos
    public static Ejercicio pinSinRepetir() {
        long v = Formulas.variacion(10, 4);
        return new Ejercicio("¿Cuántos PIN existen si se prohíbe repetir dígitos?", v + " PIN",
            new String[][]{
                {"1. Preguntas", "• ¿Producto o suma?: Producto.<br>• ¿Importa el orden?: Sí (1234 ≠ 4321).<br>"
                    + "• ¿Se usan todos?: No (4 de 10 dígitos).<br>• ¿Se repiten?: No.",
                    "Importa el orden, se usa solo una parte y no hay repetición: es una <b>Variación ordinaria</b>."},
                {"2. Datos", "n = 10 dígitos (0 al 9)<br>k = 4 posiciones del PIN",
                    "Cada dígito usado ya no está disponible para la siguiente posición."},
                {"3. Fórmula", simbolo("V", "n", "k") + " = n! / (n − k)! &nbsp;→&nbsp; " + simbolo("V", "10", "4"),
                    "Se usa V cuando todos los dígitos deben ser distintos."},
                {"4. Procedimiento", simbolo("V", "10", "4") + " = 10! / (10 − 4)! = 10! / 6!<br>"
                    + "= (10 · 9 · 8 · 7 · 6!) / 6!<br>= 10 · 9 · 8 · 7 = <b>" + v + "</b>",
                    "Se expande 10! hasta 6! para cancelarlo con el denominador."},
                {"5. Respuesta", "Existen <b>" + v + "</b> PIN con sus 4 dígitos distintos.",
                    "Prohibir repeticiones deja casi la mitad de los PIN: es menos seguro."}
            });
    }

    // 3) C(10,4): qué 4 teclas se usan, sin importar el orden
    public static Ejercicio gruposDeTeclas() {
        long c = Formulas.combinacion(10, 4);
        return new Ejercicio("¿Cuántos grupos de 4 teclas distintas se pueden elegir del teclado?", c + " grupos",
            new String[][]{
                {"1. Preguntas", "• ¿Producto o suma?: Producto (selección conjunta).<br>• ¿Importa el orden?: No.<br>"
                    + "• ¿Se usan todos?: No (k &lt; n).<br>• ¿Se repiten?: No.",
                    "Solo interesa qué teclas se usan, no en qué orden: es una <b>Combinación ordinaria</b>."},
                {"2. Datos", "n = 10 teclas<br>k = 4 teclas elegidas",
                    "Se elige un grupo de 4 entre las 10 teclas."},
                {"3. Fórmula", simbolo("C", "n", "k") + " = n! / (k! · (n − k)!) &nbsp;→&nbsp; " + simbolo("C", "10", "4"),
                    "Se usa C cuando no importa el orden."},
                {"4. Procedimiento", simbolo("C", "10", "4") + " = 10! / (4! · 6!)<br>"
                    + "= (10 · 9 · 8 · 7 · 6!) / ((4 · 3 · 2 · 1) · 6!)<br>= 5040 / 24 = <b>" + c + "</b>",
                    "Se cancela 6! y se divide para 4! = 24."},
                {"5. Respuesta", "Se pueden elegir <b>" + c + "</b> grupos de 4 teclas.",
                    "Cada grupo se puede ordenar de 24 formas: 210 · 24 = 5040."}
            });
    }

    // 4) P(4): el ladrón vio las 4 teclas, pero no el orden
    public static Ejercicio ordenDeTeclas() {
        long p = Formulas.permutacion(4);
        return new Ejercicio("Un ladrón vio qué 4 teclas distintas se usaron. ¿Cuántos órdenes debe probar?", p + " órdenes",
            new String[][]{
                {"1. Preguntas", "• ¿Producto o suma?: Producto (etapas sucesivas).<br>• ¿Importa el orden?: Sí.<br>"
                    + "• ¿Se usan todos?: Sí (las 4 teclas).<br>• ¿Se repiten?: No.",
                    "Se ordenan todos los elementos sin repetir: es una <b>Permutación ordinaria</b>."},
                {"2. Datos", "n = 4 teclas vistas", "Ya se conocen los dígitos; solo falta el orden."},
                {"3. Fórmula", "P<sub>n</sub> = n! &nbsp;→&nbsp; P<sub>4</sub>",
                    "Se usa P al ordenar todos los elementos."},
                {"4. Procedimiento", "P<sub>4</sub> = 4! = 4 · 3 · 2 · 1 = <b>" + p + "</b>",
                    "Se desarrolla el factorial hasta la unidad."},
                {"5. Respuesta", "Solo quedan <b>" + p + "</b> órdenes posibles.",
                    "De 10000 PIN se pasa a 24: por eso hay que tapar el teclado."}
            });
    }

    // 5) Laplace: adivinar el PIN antes del bloqueo
    public static Ejercicio adivinarPin(int intentos) {
        long omega = Formulas.variacionRepeticion(10, 4);
        long ordenes = Formulas.permutacion(4);
        double p = Formulas.laplace(intentos, omega);
        return new Ejercicio("¿Qué probabilidad hay de adivinar el PIN en " + intentos + " intentos?", porcentaje(p),
            new String[][]{
                {"1. Preguntas", "• ¿Experimento?: Probar " + intentos + " PIN distintos.<br>"
                    + "• ¿Equiprobable?: Sí (PIN elegido al azar).<br>• ¿Orden?: Sí. &nbsp; • ¿Reemplazo?: Sí (dígitos repetidos).",
                    "Todos los PIN tienen igual probabilidad: se aplica la <b>Regla de Laplace</b>."},
                {"2. Datos", "Ω: todos los PIN → n(Ω) = " + simbolo("VR", "10", "4") + " = " + omega + "<br>"
                    + "A: \"acertar el PIN\" → n(A) = " + intentos + "<br>"
                    + "B: \"acertar si vio las 4 teclas\" → n(Ω<sub>B</sub>) = P<sub>4</sub> = " + ordenes + ", n(B) = " + intentos,
                    "Se cuentan los casos posibles con combinatoria y los favorables son los intentos."},
                {"3. Resolución", "P(A) = n(A) / n(Ω) = " + resultadoLaplace(intentos, omega) + "<br>"
                    + "P(A<sup>c</sup>) = 1 − P(A) = " + resultadoLaplace(omega - intentos, omega) + "<br>"
                    + "P(B) = " + resultadoLaplace(intentos, ordenes),
                    "Se divide n(A) entre n(Ω) y se usa el complemento."},
                {"4. Respuesta", "P(A) = <b>" + porcentaje(p) + "</b>, &nbsp;P(A<sup>c</sup>) = <b>"
                    + porcentaje(Formulas.complemento(p)) + "</b>, &nbsp;P(B) = <b>"
                    + porcentaje(Formulas.laplace(intentos, ordenes)) + "</b>", "Fracción simplificada y porcentaje."},
                {"5. Interpretación", "Bloquear la cuenta al fallo " + intentos + " deja un riesgo mínimo, "
                    + "salvo que el ladrón haya visto las teclas.", "Justifica la regla de bloqueo del cajero."}
            });
    }

    // 6) Laplace y combinaciones con el historial real de movimientos
    public static Ejercicio historial(int aprobados, int rechazados) {
        int n = aprobados + rechazados;
        String pregunta = "Se eligen movimientos al azar para revisarlos. ¿Qué probabilidad hay de que sean rechazados?";
        if (n < 2) {
            return new Ejercicio(pregunta, "Sin datos", new String[][]{
                {"Aviso", "Haga al menos 2 retiros o depósitos y vuelva a esta ventana.",
                    "Se necesitan 2 movimientos para elegir una pareja."}});
        }
        long parejas = Formulas.combinacion(n, 2);
        long ambos = Formulas.combinacion(rechazados, 2);
        long uno = (long) rechazados * aprobados;
        return new Ejercicio(pregunta, porcentaje(Formulas.laplace(rechazados, n)), new String[][]{
            {"1. Preguntas", "• ¿Experimento?: Elegir 1 movimiento, y luego una pareja, al azar.<br>"
                + "• ¿Equiprobable?: Sí. &nbsp; • ¿Orden?: No. &nbsp; • ¿Reemplazo?: No.",
                "Sin orden ni reemplazo se cuenta con <b>Combinaciones</b> y se aplica <b>Laplace</b>."},
            {"2. Datos", "Historial: " + n + " movimientos (" + rechazados + " rechazados y " + aprobados + " aprobados)<br>"
                + "R: \"1 movimiento rechazado\" → n(R) = " + rechazados + ", n(Ω) = " + n + "<br>"
                + "Parejas: n(Ω<sub>2</sub>) = " + simbolo("C", "" + n, "2") + " = (" + n + " · " + (n - 1) + ") / 2 = " + parejas,
                "Los datos salen de la tabla de movimientos."},
            {"3. Resolución", "P(R) = n(R) / n(Ω) = " + resultadoLaplace(rechazados, n) + "<br>"
                + "P(R<sup>c</sup>) = 1 − P(R) = " + resultadoLaplace(aprobados, n) + "<br>"
                + "P(ambos rechazados) = " + simbolo("C", "" + rechazados, "2") + " / " + simbolo("C", "" + n, "2")
                + " = " + resultadoLaplace(ambos, parejas) + "<br>"
                + "P(exactamente uno) = (" + rechazados + " · " + aprobados + ") / " + simbolo("C", "" + n, "2")
                + " = " + resultadoLaplace(uno, parejas),
                "Casos favorables entre casos posibles; luego se simplifica la fracción."},
            {"4. Respuesta", "Un movimiento al azar es rechazado con probabilidad <b>"
                + porcentaje(Formulas.laplace(rechazados, n)) + "</b>; los dos de una pareja, con <b>"
                + porcentaje(Formulas.laplace(ambos, parejas)) + "</b>.", "Fracción simplificada y porcentaje."},
            {"5. Interpretación", "Muestra qué tan frecuentes son los errores del usuario en esta sesión.",
                "Un porcentaje alto indica que necesita ayuda para usar el cajero."}
        });
    }

    // 7) Permutación con repetición: orden en que salen los billetes de un retiro
    public static Ejercicio ordenDeBilletes(int[] b) {
        int[] valores = {50, 20, 10};
        int n = b[0] + b[1] + b[2];
        long pr = Formulas.permutacionRepeticion(n, b);
        long abajo = 1;
        String detalle = "", cantidades = "", factoriales = "";
        for (int i = 0; i < b.length; i++) {
            if (b[i] == 0) continue;
            String coma = detalle.isEmpty() ? "" : ", ";
            detalle += coma + b[i] + " de $" + valores[i];
            cantidades += coma + b[i];
            factoriales += (factoriales.isEmpty() ? "" : " · ") + b[i] + "!";
            abajo *= Formulas.permutacion(b[i]);
        }
        String simbolo = simbolo("PR", "" + n, cantidades);
        return new Ejercicio("Salieron estos billetes: " + detalle + ". ¿En cuántos órdenes distintos pueden salir?",
            pr + (pr == 1 ? " orden" : " órdenes"), new String[][]{
                {"1. Preguntas", "• ¿Importa el orden?: Sí. &nbsp; • ¿Se usan todos?: Sí.<br>"
                    + "• ¿Se repiten?: Sí, los billetes del mismo valor se consideran iguales.",
                    "Cambiar dos billetes iguales no crea un orden nuevo: es una <b>Permutación con repetición</b>."},
                {"2. Datos", "n = " + n + " billetes<br>Iguales: " + detalle, "Se cuenta cuántos billetes hay de cada valor."},
                {"3. Fórmula", "PR = n! / (n<sub>1</sub>! · n<sub>2</sub>! · …) &nbsp;→&nbsp; " + simbolo,
                    "Se divide para los factoriales de los repetidos."},
                {"4. Procedimiento", simbolo + " = " + n + "! / (" + factoriales + ") = " + Formulas.permutacion(n)
                    + " / " + abajo + " = <b>" + pr + "</b>", "Se resuelven los factoriales y se divide."},
                {"5. Respuesta", "Los billetes pueden salir en <b>" + pr + "</b> " + (pr == 1 ? "orden." : "órdenes distintos."),
                    "Es el mismo método de la palabra PROGRAMAR."}
            });
    }

    // 8) Código con restricción: comprobante de 5 dígitos que no empieza en cero
    public static Ejercicio comprobante(int numero) {
        long omega = 9 * Formulas.variacionRepeticion(10, 4);
        long distintos = 9 * Formulas.variacion(9, 4);
        boolean cumple = String.valueOf(numero).chars().distinct().count() == 5;
        return new Ejercicio("Comprobante " + numero + ": ¿qué probabilidad hay de que sus 5 dígitos sean distintos?",
            porcentaje(Formulas.laplace(distintos, omega)), new String[][]{
                {"1. Preguntas", "• ¿Importa el orden?: Sí. &nbsp; • ¿Equiprobable?: Sí (número al azar).<br>"
                    + "• ¿Se repiten?: En Ω sí; en el evento A no.",
                    "Se cuenta con <b>Variaciones</b> y se aplica la <b>Regla de Laplace</b>."},
                {"2. Datos", "La primera posición no puede ser 0: tiene 9 opciones.<br>"
                    + "n(Ω) = 9 · " + simbolo("VR", "10", "4") + " = 9 · 10000 = " + omega,
                    "Se separa la primera posición de las otras 4."},
                {"3. Resolución", "A: \"5 dígitos distintos\" → n(A) = 9 · " + simbolo("V", "9", "4")
                    + " = 9 · (9 · 8 · 7 · 6) = " + distintos + "<br>P(A) = " + resultadoLaplace(distintos, omega),
                    "Tras elegir la primera quedan 9 dígitos para 4 posiciones."},
                {"4. Respuesta", "El " + numero + (cumple ? " <b>sí</b> tiene" : " <b>no</b> tiene")
                    + " sus 5 dígitos distintos. P(A) = <b>" + porcentaje(Formulas.laplace(distintos, omega)) + "</b>",
                    "Fracción simplificada y porcentaje."},
                {"5. Interpretación", "Cerca de 3 de cada 10 comprobantes no repiten dígitos.", "Haga varios depósitos para comprobarlo."}
            });
    }

    // 9) Intentos del PIN: cada PIN fallado se descarta (sin reemplazo)
    public static String intentos(int fallidos) {
        long omega = Formulas.variacionRepeticion(10, 4);
        StringBuilder sb = new StringBuilder(ESTILO + INICIO_TABLA
                + "<tr bgcolor='#0B5D4B' style='color:#FFFFFF'><td><b>Intento</b></td><td><b>PIN que quedan</b></td>"
                + "<td><b>P(acertar)</b></td><td><b>P(fallar)</b></td><td><b>Estado</b></td></tr>");
        for (int i = 0; i < 3; i++) {
            long quedan = omega - i;
            String estado = i < fallidos ? "Falló" : i == fallidos ? "<b>Ahora</b>" : "Pendiente";
            String fondo = i < fallidos ? "#F6DCDA" : i == fallidos ? "#FFF3CF" : "#FFFFFF";
            sb.append("<tr bgcolor='").append(fondo).append("'><td><b>").append(i + 1).append("</b></td><td>").append(quedan)
              .append("</td><td>1/").append(quedan).append("</td><td>").append(quedan - 1).append("/").append(quedan)
              .append("</td><td>").append(estado).append("</td></tr>");
        }
        return sb.append("</table><p style='margin-top:8'><b>Fallar los 3</b> (regla del producto; se cancelan los iguales):<br>")
                .append("P(A<sup>c</sup>) = 9999/10000 · 9998/9999 · 9997/9998 = 9997/10000</p>")
                .append("<p style='margin-top:6'><b>Acertar en alguno</b> (complemento):<br>P(A) = 1 − 9997/10000 = ")
                .append(resultadoLaplace(3, omega)).append("</p></body></html>").toString();
    }

    // 10) Unión de eventos: P(T ∪ R) = P(T) + P(R) − P(T ∩ R)
    public static String union(int n, int retiros, int rechazados, int ambos) {
        if (n == 0) return ESTILO + "Aún no hay movimientos en esta sesión.</body></html>";
        return ESTILO + "<b>¿Retiro (T) o rechazado (R)?</b> &nbsp;Unión de eventos<br>"
                + "P(T) = " + retiros + "/" + n + ", &nbsp;P(R) = " + rechazados + "/" + n
                + ", &nbsp;P(T ∩ R) = " + ambos + "/" + n + "<br>"
                + "P(T ∪ R) = P(T) + P(R) − P(T ∩ R)<br>= "
                + resultadoLaplace(retiros + rechazados - ambos, n) + "</body></html>";
    }

    public static Ejercicio aviso(String titulo, String texto) {
        return new Ejercicio(titulo, "", new String[][]{{"Aviso", texto, "El ejercicio usa los datos de su operación."}});
    }

    // ── Ayudas para escribir las fórmulas ──────────────────────────────────

    // Ejemplo: 4/6 = 2/3 ≈ 0.6667 → 66.67 %
    private static String resultadoLaplace(long favorables, long posibles) {
        double p = Formulas.laplace(favorables, posibles);
        long d = mcd(favorables, posibles);
        String original = favorables + "/" + posibles;
        String simple = (favorables / d) + "/" + (posibles / d);
        boolean exacto = Math.abs(p * 10000 - Math.round(p * 10000)) < 1e-9;
        return original + (simple.equals(original) ? "" : " = " + simple)
                + String.format(Locale.US, " %s %.4f → <b>%s</b>", exacto ? "=" : "≈", p, porcentaje(p));
    }

    // Máximo común divisor, para simplificar fracciones
    private static long mcd(long a, long b) {
        return b == 0 ? a : mcd(b, a % b);
    }

    public static String porcentaje(double p) {
        return String.format(Locale.US, "%.2f %%", p * 100);
    }

    private static String simbolo(String letra, String n, String k) {
        return letra + "<sup>" + n + "</sup><sub>" + k + "</sub>";
    }

    private static final String ESTILO =
            "<html><body style='font-family:Segoe UI; font-size:12pt; color:#212B30'>";
    private static final String INICIO_TABLA =
            "<table width='100%' cellspacing='1' cellpadding='6' bgcolor='#C4CBCF'>";

    private static String tabla(String[][] pasos) {
        StringBuilder sb = new StringBuilder(ESTILO + INICIO_TABLA
                + "<tr bgcolor='#0B5D4B' style='color:#FFFFFF'><td width='17%'><b>Paso</b></td>"
                + "<td width='52%'><b>Desarrollo</b></td><td width='31%'><b>¿Por qué?</b></td></tr>");
        for (String[] p : pasos) {
            sb.append("<tr bgcolor='#FFFFFF'><td bgcolor='#E8F3EE'><b>").append(p[0]).append("</b></td><td>")
              .append(p[1]).append("</td><td>").append(p[2]).append("</td></tr>");
        }
        return sb.append("</table></body></html>").toString();
    }
}

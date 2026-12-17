package Model;

/** Fórmulas de la Unidad 2: teoría combinatoria (2.1) y probabilidad discreta (2.2). */
public class Formulas {

    // ── 2.1 Teoría combinatoria ────────────────────────────────────────────

    // Permutación: P(n) = n!     (importa el orden y se usan todos)
    public static long permutacion(int n) {
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado = resultado * i;
        }
        return resultado;
    }

    // Permutación con repetición: PR = n! / (n1! · n2! · ...)     (hay elementos iguales)
    public static long permutacionRepeticion(int n, int... iguales) {
        long resultado = permutacion(n);
        for (int cantidad : iguales) {
            resultado = resultado / permutacion(cantidad);
        }
        return resultado;
    }

    // Variación: V(n,k) = n! / (n - k)!     (importa el orden, no se repiten)
    // Al cancelar (n - k)! quedan k factores: n · (n - 1) · (n - 2) ...
    public static long variacion(int n, int k) {
        long resultado = 1;
        for (int i = 0; i < k; i++) {
            resultado = resultado * (n - i);
        }
        return resultado;
    }

    // Variación con repetición: VR(n,k) = n^k     (importa el orden, sí se repiten)
    public static long variacionRepeticion(int n, int k) {
        return (long) Math.pow(n, k);
    }

    // Combinación: C(n,k) = n! / (k! · (n - k)!)     (no importa el orden)
    public static long combinacion(int n, int k) {
        return variacion(n, k) / permutacion(k);
    }

    // ── 2.2 Probabilidad discreta ──────────────────────────────────────────

    // Regla de Laplace: P(A) = n(A) / n(Ω)
    public static double laplace(long favorables, long posibles) {
        return (double) favorables / posibles;
    }

    // Complemento: P(Aᶜ) = 1 - P(A)
    public static double complemento(double p) {
        return 1 - p;
    }

    // Comprueba la fórmula: cuántos de n ladrones adivinan un PIN al azar.
    // Cada ladrón prueba 0000, 0001, 0002... hasta agotar sus intentos.
    public static int simularRobos(int ladrones, int intentos) {
        int aciertos = 0;
        for (int i = 0; i < ladrones; i++) {
            int pinReal = (int) (Math.random() * variacionRepeticion(10, 4));    // 0 a 9999
            if (pinReal < intentos) {
                aciertos = aciertos + 1;
            }
        }
        return aciertos;
    }
}

/**
 * Significancia de la correlacion: que tan probable es que una r tan alta sea
 * pura casualidad.
 *
 * Ejemplo: con solo 2 puntos siempre sale r = 1, pero eso no prueba nada.
 *
 * Pasos:
 *   1. x = |r| * raiz(n - 2) / raiz(1 - r^2)
 *   2. p = area bajo la curva t (con n - 2 grados de libertad) de 0 a x
 *          (se calcula con la regla de Simpson del Programa 5)
 *   3. tail area = 1 - 2 * p
 *
 * Regla: tail area <= 0.05  -> evidencia fuerte de que si hay relacion
 *        tail area >= 0.20  -> la relacion se explica por casualidad
 */
public class Significance {

    static final double STRONG_LIMIT = 0.05;
    static final double CHANCE_LIMIT = 0.20;

    private double dblR;
    private int intN;
    private double dblE;

    private double dblXValue;
    private double dblP;
    private double dblTailArea;

    public Significance(double dblR, int intN, double dblE) {
        if (intN < 3) {
            throw new IllegalArgumentException("n debe ser >= 3: " + intN);
        }
        if (dblE <= 0) {
            throw new IllegalArgumentException("E debe ser > 0: " + dblE);
        }
        this.dblR = dblR;
        this.intN = intN;
        this.dblE = dblE;
    }

    /** Ejecuta los 3 pasos en orden. */
    public void computeAll() {
        computeXValue();
        computeP();
        computeTailArea();
    }

    /** Paso 1: x = |r| * raiz(n - 2) / raiz(1 - r^2). */
    public void computeXValue() {
        double numerator = Math.abs(dblR) * Math.sqrt(intN - 2);
        double denominator = Math.sqrt(1 - dblR * dblR);
        if (denominator == 0) {
            // r = 1 o r = -1: los puntos forman una recta perfecta, x crece sin limite
            dblXValue = Double.POSITIVE_INFINITY;
        } else {
            dblXValue = numerator / denominator;
        }
    }

    /** Paso 2: p = area bajo la curva t de 0 a x, con n - 2 grados de libertad. */
    public void computeP() {
        if (Double.isInfinite(dblXValue)) {
            dblP = 0.5;      // toda la mitad de la curva
        } else {
            Logic logic = new Logic(SearchX.INITIAL_SEGMENTS, dblE, getDof(), 0.0, dblXValue);
            logic.logic1a();
            dblP = logic.getDblResult();
        }
    }

    /** Paso 3: tail area = 1 - 2 * p. */
    public void computeTailArea() {
        dblTailArea = 1 - 2 * dblP;
    }

    /** Grados de libertad: n - 2. */
    public int getDof() {
        return intN - 2;
    }

    /** Explica en palabras que significa la tail area. */
    public static String interpret(double tailArea) {
        if (tailArea <= STRONG_LIMIT) {
            return "tail area <= 0.05: evidencia fuerte de que SI hay relacion";
        }
        if (tailArea >= CHANCE_LIMIT) {
            return "tail area >= 0.20: la relacion se explica por casualidad";
        }
        return "tail area entre 0.05 y 0.20: evidencia intermedia, no se afirma ni se descarta";
    }

    public double getDblXValue() { return dblXValue; }
    public double getDblP() { return dblP; }
    public double getDblTailArea() { return dblTailArea; }
}

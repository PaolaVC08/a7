/**
 * Correlacion y regresion lineal de dos listas de numeros: x (lo que estimamos)
 * y y (lo que realmente paso).
 *
 * La idea: buscar la recta  y = beta0 + beta1 * x  que mejor se acerca a los puntos,
 * y medir con "r" que tan bien se alinean los puntos sobre esa recta
 * (r cerca de 1 = casi una recta perfecta, r cerca de 0 = no hay relacion).
 *
 * Los pasos van en este orden:
 *   1. x*y, x^2 y y^2 de cada fila
 *   2. Sumas de cada columna
 *   3. Promedios de x y de y
 *   4. beta1 = (Sxy - n*x_prom*y_prom) / (Sx2 - n*x_prom^2)
 *   5. beta0 = y_prom - beta1 * x_prom
 *   6. r = (n*Sxy - Sx*Sy) / raiz( (n*Sx2 - Sx^2) * (n*Sy2 - Sy^2) )
 *   7. r^2 = r * r
 */
public class Regression {

    private double[] dblX;
    private double[] dblY;
    private int intN;

    private double[] dblXY;     // x * y de cada fila
    private double[] dblX2;     // x al cuadrado de cada fila
    private double[] dblY2;     // y al cuadrado de cada fila

    private double dblSumX;
    private double dblSumY;
    private double dblSumXY;
    private double dblSumX2;
    private double dblSumY2;

    private double dblAvgX;
    private double dblAvgY;

    private double dblBeta1Numerator;
    private double dblBeta1Denominator;
    private double dblBeta1;
    private double dblBeta0;

    private double dblRNumerator;
    private double dblRPartX;
    private double dblRPartY;
    private double dblRDenominator;
    private double dblR;
    private double dblR2;

    public Regression(double[] x, double[] y) {
        if (x == null || y == null) {
            throw new IllegalArgumentException("Las listas x y y no pueden ser nulas");
        }
        if (x.length != y.length) {
            throw new IllegalArgumentException(
                    "x y y deben tener la misma cantidad de datos: " + x.length + " y " + y.length);
        }
        if (x.length < 3) {
            throw new IllegalArgumentException(
                    "Se necesitan al menos 3 datos (n - 2 debe ser >= 1): " + x.length);
        }
        intN = x.length;
        dblX = x.clone();
        dblY = y.clone();
    }

    /** Ejecuta todos los pasos en orden. */
    public void computeAll() {
        computeProducts();
        computeSums();
        computeAverages();
        computeBeta1();
        computeBeta0();
        computeR();
        computeR2();
    }

    /** Paso 1: x*y, x^2 y y^2 de cada fila. */
    public void computeProducts() {
        dblXY = new double[intN];
        dblX2 = new double[intN];
        dblY2 = new double[intN];
        for (int i = 0; i < intN; i++) {
            dblXY[i] = dblX[i] * dblY[i];
            dblX2[i] = dblX[i] * dblX[i];
            dblY2[i] = dblY[i] * dblY[i];
        }
    }

    /** Paso 2: suma de cada columna. */
    public void computeSums() {
        dblSumX = 0;
        dblSumY = 0;
        dblSumXY = 0;
        dblSumX2 = 0;
        dblSumY2 = 0;
        for (int i = 0; i < intN; i++) {
            dblSumX = dblSumX + dblX[i];
            dblSumY = dblSumY + dblY[i];
            dblSumXY = dblSumXY + dblXY[i];
            dblSumX2 = dblSumX2 + dblX2[i];
            dblSumY2 = dblSumY2 + dblY2[i];
        }
    }

    /** Paso 3: promedio = suma / n. */
    public void computeAverages() {
        dblAvgX = dblSumX / intN;
        dblAvgY = dblSumY / intN;
    }

    /** Paso 4: beta1 = (Sxy - n*x_prom*y_prom) / (Sx2 - n*x_prom^2). */
    public void computeBeta1() {
        dblBeta1Numerator = dblSumXY - intN * dblAvgX * dblAvgY;
        dblBeta1Denominator = dblSumX2 - intN * dblAvgX * dblAvgX;
        if (Math.abs(dblBeta1Denominator) < 1e-12) {
            throw new IllegalArgumentException("Todos los valores de x son iguales");
        }
        dblBeta1 = dblBeta1Numerator / dblBeta1Denominator;
    }

    /** Paso 5: beta0 = y_prom - beta1 * x_prom. */
    public void computeBeta0() {
        dblBeta0 = dblAvgY - dblBeta1 * dblAvgX;
    }

    /** Paso 6: r = (n*Sxy - Sx*Sy) / raiz( (n*Sx2 - Sx^2) * (n*Sy2 - Sy^2) ). */
    public void computeR() {
        dblRNumerator = intN * dblSumXY - dblSumX * dblSumY;
        dblRPartX = intN * dblSumX2 - dblSumX * dblSumX;
        dblRPartY = intN * dblSumY2 - dblSumY * dblSumY;
        dblRDenominator = Math.sqrt(dblRPartX * dblRPartY);
        if (dblRDenominator == 0) {
            throw new IllegalArgumentException("Todos los valores de x o de y son iguales");
        }
        dblR = dblRNumerator / dblRDenominator;
    }

    /** Paso 7: r^2 = r * r. */
    public void computeR2() {
        dblR2 = dblR * dblR;
    }

    /** Prediccion mejorada: yk = beta0 + beta1 * xk. */
    public double computePrediction(double xk) {
        return dblBeta0 + dblBeta1 * xk;
    }

    public int getIntN() { return intN; }
    public double[] getDblX() { return dblX; }
    public double[] getDblY() { return dblY; }
    public double[] getDblXY() { return dblXY; }
    public double[] getDblX2() { return dblX2; }
    public double[] getDblY2() { return dblY2; }
    public double getDblSumX() { return dblSumX; }
    public double getDblSumY() { return dblSumY; }
    public double getDblSumXY() { return dblSumXY; }
    public double getDblSumX2() { return dblSumX2; }
    public double getDblSumY2() { return dblSumY2; }
    public double getDblAvgX() { return dblAvgX; }
    public double getDblAvgY() { return dblAvgY; }
    public double getDblBeta1Numerator() { return dblBeta1Numerator; }
    public double getDblBeta1Denominator() { return dblBeta1Denominator; }
    public double getDblBeta1() { return dblBeta1; }
    public double getDblBeta0() { return dblBeta0; }
    public double getDblRNumerator() { return dblRNumerator; }
    public double getDblRPartX() { return dblRPartX; }
    public double getDblRPartY() { return dblRPartY; }
    public double getDblRDenominator() { return dblRDenominator; }
    public double getDblR() { return dblR; }
    public double getDblR2() { return dblR2; }
}

import java.util.Locale;

/**
 * Junta todos los calculos para un conjunto de datos y escribe el reporte
 * paso a paso: correlacion, significancia, regresion, prediccion e intervalo.
 */
public class Analysis {

    private String title;
    private String xName;
    private String yName;
    private double[] dblX;
    private double[] dblY;
    private double dblXk;
    private double dblE;

    private Regression regression;
    private Significance significance;
    private PredictionInterval interval;
    private double dblYk;
    private String report = "";

    public Analysis(String title, String xName, String yName,
                    double[] dblX, double[] dblY, double dblXk, double dblE) {
        this.title = title;
        this.xName = xName;
        this.yName = yName;
        this.dblX = dblX;
        this.dblY = dblY;
        this.dblXk = dblXk;
        this.dblE = dblE;
    }

    /** Hace todos los calculos y arma el reporte. */
    public void run() {
        regression = new Regression(dblX, dblY);
        regression.computeAll();

        significance = new Significance(regression.getDblR(), regression.getIntN(), dblE);
        significance.computeAll();

        dblYk = regression.computePrediction(dblXk);

        interval = new PredictionInterval(regression, dblXk, dblYk, dblE);
        interval.computeAll();

        report = buildReport();
    }

    // ------------------------------------------------------------------
    // Reporte
    // ------------------------------------------------------------------

    private String buildReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("==============================================================\n");
        sb.append(title).append("\n");
        sb.append("==============================================================\n");
        sb.append(String.format(Locale.US, "x = %s   |   y = %s%n", xName, yName));
        sb.append(String.format(Locale.US, "n = %d datos, estimacion nueva xk = %s%n%n",
                regression.getIntN(), num(dblXk)));
        appendDataTable(sb);
        appendStep1(sb);
        appendStep2(sb);
        appendStep3(sb);
        appendStep4(sb);
        appendStep5(sb);
        return sb.toString();
    }

    private void appendDataTable(StringBuilder sb) {
        sb.append(String.format("%3s %11s %11s %14s %14s %14s%n", "i", "x", "y", "x*y", "x^2", "y^2"));
        for (int i = 0; i < regression.getIntN(); i++) {
            sb.append(String.format(Locale.US, "%3d %11.3f %11.3f %14.3f %14.3f %14.3f%n",
                    i + 1, regression.getDblX()[i], regression.getDblY()[i],
                    regression.getDblXY()[i], regression.getDblX2()[i], regression.getDblY2()[i]));
        }
        sb.append(String.format(Locale.US, "Suma %10.3f %11.3f %14.3f %14.3f %14.3f%n",
                regression.getDblSumX(), regression.getDblSumY(), regression.getDblSumXY(),
                regression.getDblSumX2(), regression.getDblSumY2()));
        sb.append(String.format(Locale.US, "Promedio de x = %s, promedio de y = %s%n%n",
                num(regression.getDblAvgX()), num(regression.getDblAvgY())));
    }

    private void appendStep1(StringBuilder sb) {
        sb.append("PASO 1. CORRELACION (que tan alineados estan los puntos)\n");
        sb.append("  r = (n*Sxy - Sx*Sy) / raiz( (n*Sx2 - Sx^2) * (n*Sy2 - Sy^2) )\n");
        sb.append(String.format(Locale.US, "  numerador   = n*Sxy - Sx*Sy       = %s%n",
                num(regression.getDblRNumerator())));
        sb.append(String.format(Locale.US, "  parte de x  = n*Sx2 - Sx^2        = %s%n",
                num(regression.getDblRPartX())));
        sb.append(String.format(Locale.US, "  parte de y  = n*Sy2 - Sy^2        = %s%n",
                num(regression.getDblRPartY())));
        sb.append(String.format(Locale.US, "  denominador = raiz(parte x * parte y) = %s%n",
                num(regression.getDblRDenominator())));
        sb.append(String.format(Locale.US, "  r   = numerador / denominador = %.9f%n", regression.getDblR()));
        sb.append(String.format(Locale.US, "  r^2 = r * r                   = %.9f%n%n", regression.getDblR2()));
    }

    private void appendStep2(StringBuilder sb) {
        sb.append("PASO 2. SIGNIFICANCIA (puede ser casualidad?)\n");
        sb.append("  x = |r| * raiz(n - 2) / raiz(1 - r^2)\n");
        sb.append(String.format(Locale.US, "    = %.9f * raiz(%d) / raiz(1 - %.9f) = %.9f%n",
                Math.abs(regression.getDblR()), regression.getIntN() - 2, regression.getDblR2(),
                significance.getDblXValue()));
        sb.append(String.format(Locale.US,
                "  p = area bajo la curva t con n - 2 = %d grados de libertad, de 0 a x%n",
                significance.getDof()));
        sb.append(String.format(Locale.US, "    p = %.9f   (regla de Simpson del Programa 5)%n",
                significance.getDblP()));
        sb.append(String.format(Locale.US, "  tail area = 1 - 2*p = 1 - 2*%.9f = %.10f = %s%n",
                significance.getDblP(), significance.getDblTailArea(), sci(significance.getDblTailArea())));
        sb.append("  ").append(Significance.interpret(significance.getDblTailArea())).append("\n\n");
    }

    private void appendStep3(StringBuilder sb) {
        sb.append("PASO 3. REGRESION LINEAL (la recta  y = beta0 + beta1 * x)\n");
        sb.append("  beta1 = (Sxy - n*x_prom*y_prom) / (Sx2 - n*x_prom^2)\n");
        sb.append(String.format(Locale.US, "        = %s / %s = %.9f%n",
                num(regression.getDblBeta1Numerator()), num(regression.getDblBeta1Denominator()),
                regression.getDblBeta1()));
        sb.append("  beta0 = y_prom - beta1 * x_prom\n");
        sb.append(String.format(Locale.US, "        = %s - %.9f * %s = %.9f%n%n",
                num(regression.getDblAvgY()), regression.getDblBeta1(),
                num(regression.getDblAvgX()), regression.getDblBeta0()));
    }

    private void appendStep4(StringBuilder sb) {
        sb.append("PASO 4. PREDICCION MEJORADA\n");
        sb.append("  yk = beta0 + beta1 * xk\n");
        sb.append(String.format(Locale.US, "     = %.9f + %.9f * %s = %.9f%n%n",
                regression.getDblBeta0(), regression.getDblBeta1(), num(dblXk), dblYk));
    }

    private void appendStep5(StringBuilder sb) {
        int n = regression.getIntN();
        sb.append("PASO 5. INTERVALO DE PREDICCION AL 70%\n");
        sb.append("  Que tanto falla la recta en cada punto: error = y - (beta0 + beta1*x)\n");
        sb.append(String.format("  %3s %11s %14s %14s %16s%n", "i", "y", "recta", "error", "error^2"));
        for (int i = 0; i < n; i++) {
            double onLine = regression.getDblBeta0() + regression.getDblBeta1() * regression.getDblX()[i];
            sb.append(String.format(Locale.US, "  %3d %11.3f %14.3f %14.3f %16.3f%n",
                    i + 1, regression.getDblY()[i], onLine,
                    interval.getDblErrors()[i], interval.getDblErrorsSquared()[i]));
        }
        sb.append(String.format(Locale.US, "  sigma = raiz( suma de error^2 / (n - 2) ) = raiz( %s / %d ) = %.9f%n",
                num(interval.getDblSumErrorsSquared()), n - 2, interval.getDblSigma()));
        sb.append(String.format(Locale.US,
                "  t(0.35, %d) = x tal que el area de 0 a x vale 0.35 = %.9f   (Programa 6, %d intentos)%n",
                n - 2, interval.getDblTValue(), interval.getIntTAttempts()));
        sb.append(String.format(Locale.US, "  Sxx = suma de (x - x_prom)^2 = %s%n", num(interval.getDblSxx())));
        sb.append("  Range = t * sigma * raiz( 1 + 1/n + (xk - x_prom)^2 / Sxx )\n");
        sb.append(String.format(Locale.US, "        = %.9f * %.9f * raiz( %.9f )%n",
                interval.getDblTValue(), interval.getDblSigma(), interval.getDblInsideRoot()));
        sb.append(String.format(Locale.US, "        = %.9f%n", interval.getDblRange()));
        sb.append(String.format(Locale.US, "  UPI (70%%) = yk + Range = %.9f%n", interval.getDblUpi()));
        sb.append(String.format(Locale.US, "  LPI (70%%) = yk - Range = %.9f%n%n", interval.getDblLpi()));
    }

    private static String num(double value) {
        return String.format(Locale.US, "%.6f", value);
    }

    private static String sci(double value) {
        return String.format(Locale.US, "%.5E", value);
    }

    // ------------------------------------------------------------------
    // Resultados
    // ------------------------------------------------------------------

    public String getReport() { return report; }
    public double getDblR() { return regression.getDblR(); }
    public double getDblR2() { return regression.getDblR2(); }
    public double getDblTailArea() { return significance.getDblTailArea(); }
    public double getDblBeta0() { return regression.getDblBeta0(); }
    public double getDblBeta1() { return regression.getDblBeta1(); }
    public double getDblYk() { return dblYk; }
    public double getDblRange() { return interval.getDblRange(); }
    public double getDblUpi() { return interval.getDblUpi(); }
    public double getDblLpi() { return interval.getDblLpi(); }
    public Regression getRegression() { return regression; }
    public Significance getSignificance() { return significance; }
    public PredictionInterval getInterval() { return interval; }
}

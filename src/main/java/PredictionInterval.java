/**
 * Intervalo de prediccion al 70%: un rango alrededor de la estimacion yk donde
 * es probable (70%) que caiga el valor real.
 *
 * Pasos:
 *   1. error de cada punto = y - (beta0 + beta1 * x)   (que tanto falla la recta)
 *   2. sigma = raiz( suma de errores^2 / (n - 2) )      (error "tipico")
 *   3. t = t(0.35, n - 2): el valor x que hace que el area de la curva t de 0 a x
 *          valga 0.35 (se busca con el algoritmo del Programa 6)
 *   4. Sxx = suma de (x - x_prom)^2
 *   5. Range = t * sigma * raiz( 1 + 1/n + (xk - x_prom)^2 / Sxx )
 *   6. UPI = yk + Range   y   LPI = yk - Range
 */
public class PredictionInterval {

    /** Area de 0 a x para un intervalo de 70% (la mitad de 0.70). */
    static final double P_FOR_70_PERCENT = 0.35;

    private Regression regression;
    private double dblXk;
    private double dblYk;
    private double dblE;

    private double[] dblErrors;
    private double[] dblErrorsSquared;
    private double dblSumErrorsSquared;
    private double dblSigma;
    private double dblTValue;
    private int intTAttempts;
    private double dblSxx;
    private double dblInsideRoot;
    private double dblRange;
    private double dblUpi;
    private double dblLpi;

    public PredictionInterval(Regression regression, double dblXk, double dblYk, double dblE) {
        if (dblE <= 0) {
            throw new IllegalArgumentException("E debe ser > 0: " + dblE);
        }
        this.regression = regression;
        this.dblXk = dblXk;
        this.dblYk = dblYk;
        this.dblE = dblE;
    }

    /** Ejecuta los pasos en orden. */
    public void computeAll() {
        computeErrors();
        computeSigma();
        computeTValue();
        computeSxx();
        computeRange();
        computeLimits();
    }

    /** Paso 1: error = y - (beta0 + beta1 * x) y su cuadrado, de cada punto. */
    public void computeErrors() {
        int n = regression.getIntN();
        dblErrors = new double[n];
        dblErrorsSquared = new double[n];
        dblSumErrorsSquared = 0;
        for (int i = 0; i < n; i++) {
            double predicted = regression.getDblBeta0() + regression.getDblBeta1() * regression.getDblX()[i];
            dblErrors[i] = regression.getDblY()[i] - predicted;
            dblErrorsSquared[i] = dblErrors[i] * dblErrors[i];
            dblSumErrorsSquared = dblSumErrorsSquared + dblErrorsSquared[i];
        }
    }

    /** Paso 2: sigma = raiz( suma de errores^2 / (n - 2) ). */
    public void computeSigma() {
        dblSigma = Math.sqrt(dblSumErrorsSquared / (regression.getIntN() - 2));
    }

    /** Paso 3: t(0.35, n - 2), con la busqueda del Programa 6. */
    public void computeTValue() {
        SearchX search = new SearchX(P_FOR_70_PERCENT, regression.getIntN() - 2, dblE);
        search.search();
        dblTValue = search.getDblResultX();
        intTAttempts = search.getIntIterations();
    }

    /** Paso 4: Sxx = suma de (x - x_prom)^2. */
    public void computeSxx() {
        dblSxx = 0;
        for (int i = 0; i < regression.getIntN(); i++) {
            double difference = regression.getDblX()[i] - regression.getDblAvgX();
            dblSxx = dblSxx + difference * difference;
        }
    }

    /** Paso 5: Range = t * sigma * raiz( 1 + 1/n + (xk - x_prom)^2 / Sxx ). */
    public void computeRange() {
        double distance = dblXk - regression.getDblAvgX();
        dblInsideRoot = 1 + 1.0 / regression.getIntN() + (distance * distance) / dblSxx;
        dblRange = dblTValue * dblSigma * Math.sqrt(dblInsideRoot);
    }

    /** Paso 6: UPI = yk + Range y LPI = yk - Range. */
    public void computeLimits() {
        dblUpi = dblYk + dblRange;
        dblLpi = dblYk - dblRange;
    }

    public double[] getDblErrors() { return dblErrors; }
    public double[] getDblErrorsSquared() { return dblErrorsSquared; }
    public double getDblSumErrorsSquared() { return dblSumErrorsSquared; }
    public double getDblSigma() { return dblSigma; }
    public double getDblTValue() { return dblTValue; }
    public int getIntTAttempts() { return intTAttempts; }
    public double getDblSxx() { return dblSxx; }
    public double getDblInsideRoot() { return dblInsideRoot; }
    public double getDblRange() { return dblRange; }
    public double getDblUpi() { return dblUpi; }
    public double getDblLpi() { return dblLpi; }
}

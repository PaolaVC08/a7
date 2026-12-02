import java.util.Locale;

/**
 * Programa 7 (PSP2.1): correlacion, significancia, regresion lineal,
 * prediccion mejorada e intervalo de prediccion al 70%.
 *
 * Uso:  java App          -> corre los 4 tests
 *       java App n        -> corre solo el test n (1, 2, 3 o 4)
 */
public class App {

    /** Error aceptable E para la integral y la busqueda (muy pequeno porque tail area es diminuto). */
    static final double ERROR = 0.0000000001;
    static final String DEFAULT_OUT_FILE = "resultados.txt";

    static final String USAGE =
            "Uso: java App [test]%n"
            + "  test   numero de test, de 1 a 4 (opcional)%n"
            + "Sin parametros se ejecutan los 4 tests.%n";

    static final String[] PARAMETERS =
        {"r(x,y)", "r^2", "tail area", "beta0", "beta1", "yk", "Range", "UPI (70%)", "LPI (70%)"};

    /** Valores esperados del kit (Table 2). Los tests 3 y 4 son datos propios: sin valor esperado. */
    static final double[][] EXPECTED = {
        {0.954496574, 0.91106371, 1.77517E-05, -22.55253275, 1.727932426,
            644.4293838, 230.0017197, 874.4311035, 414.427664},
        {0.933306898, 0.871061766, 7.98203E-05, -4.038881575, 0.16812665,
            60.85800528, 27.55764748, 88.41565276, 33.3003578},
        null,
        null,
    };

    public static void main(String[] args) {
        int status = run(args, DEFAULT_OUT_FILE);
        if (status != 0) {
            System.exit(status);
        }
    }

    /** Ejecuta el programa y devuelve 0 si todo salio bien, 1 si hubo error de uso. */
    static int run(String[] args, String outFile) {
        try {
            int first = 1;
            int last = TestData.NUMBER_OF_TESTS;
            if (args.length == 1) {
                first = Integer.parseInt(args[0]);
                last = first;
            } else if (args.length > 1) {
                System.err.printf(USAGE);
                return 1;
            }
            StringBuilder text = new StringBuilder();
            for (int test = first; test <= last; test++) {
                Analysis analysis = TestData.createAnalysis(test, ERROR);
                analysis.run();
                text.append(analysis.getReport());
                text.append(buildComparison(test, analysis));
            }
            System.out.print(text);
            new Output().writeData(outFile, text.toString());
            System.out.println("Resultados guardados en " + outFile);
            return 0;
        } catch (IllegalArgumentException | IllegalStateException ex) {
            System.err.println("Error: " + ex.getMessage());
            System.err.printf(USAGE);
            return 1;
        }
    }

    /** Tabla esperado / actual / estado, como la Table 2 del kit. */
    private static String buildComparison(int test, Analysis analysis) {
        double[] actual = {
            analysis.getDblR(), analysis.getDblR2(), analysis.getDblTailArea(),
            analysis.getDblBeta0(), analysis.getDblBeta1(), analysis.getDblYk(),
            analysis.getDblRange(), analysis.getDblUpi(), analysis.getDblLpi()};
        double[] expected = EXPECTED[test - 1];

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("RESULTADOS DEL TEST %d%n", test));
        sb.append(String.format("%-12s %-16s %-16s %-8s%n", "Parametro", "Esperado", "Actual", "Estado"));
        for (int i = 0; i < PARAMETERS.length; i++) {
            if (expected == null) {
                sb.append(String.format(Locale.US, "%-12s %-16s %-16.9f %-8s%n",
                        PARAMETERS[i], "n/a", actual[i], "-"));
            } else {
                sb.append(String.format(Locale.US, "%-12s %-16.9g %-16.9g %-8s%n",
                        PARAMETERS[i], expected[i], actual[i],
                        matches(expected[i], actual[i]) ? "OK" : "FALLO"));
            }
        }
        sb.append("\n");
        return sb.toString();
    }

    /** Coincide si la diferencia es menor que una millonesima del valor esperado. */
    static boolean matches(double expected, double actual) {
        double tolerance = Math.max(1e-9, Math.abs(expected) * 1e-6);
        return Math.abs(actual - expected) <= tolerance;
    }
}

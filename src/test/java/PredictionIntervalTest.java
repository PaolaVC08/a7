import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/** Usa los datos del Test 1 del kit con xk = 386. */
class PredictionIntervalTest {

    private static final double E = 0.0000000001;
    private static final double XK = 386;

    private static Regression regression() {
        Regression regression = new Regression(
                TestData.HISTORICAL_PROXY, TestData.HISTORICAL_ACTUAL_SIZE);
        regression.computeAll();
        return regression;
    }

    private static PredictionInterval solved() {
        Regression regression = regression();
        double yk = regression.computePrediction(XK);
        PredictionInterval interval = new PredictionInterval(regression, XK, yk, E);
        interval.computeAll();
        return interval;
    }

    @Test
    void elErrorDelPrimerPuntoEsMenosDieciseisPuntoCeroSetentaYNueve() {
        assertEquals(-16.079, solved().getDblErrors()[0], 1e-3);
    }

    @Test
    void elErrorAlCuadradoEsElErrorPorSiMismo() {
        PredictionInterval interval = solved();
        double error = interval.getDblErrors()[1];
        assertEquals(error * error, interval.getDblErrorsSquared()[1], 1e-6);
    }

    @Test
    void sigmaEs197_89558() {
        assertEquals(197.89558, solved().getDblSigma(), 1e-4);
    }

    @Test
    void tDeCeroPuntoTreintaYCincoConOchoGradosEs1_108145() {
        assertEquals(1.10814544, solved().getDblTValue(), 1e-7);
    }

    @Test
    void sxxEs1074925_6() {
        assertEquals(1074925.6, solved().getDblSxx(), 1e-6);
    }

    @Test
    void rangeEs230_0017197() {
        assertEquals(230.0017197, solved().getDblRange(), 1e-4);
    }

    @Test
    void upiEs874_4311035() {
        assertEquals(874.4311035, solved().getDblUpi(), 1e-4);
    }

    @Test
    void lpiEs414_427664() {
        assertEquals(414.427664, solved().getDblLpi(), 1e-4);
    }

    @Test
    void elIntervaloEsSimetricoAlrededorDeYk() {
        PredictionInterval interval = solved();
        double yk = regression().computePrediction(XK);
        assertEquals(yk, (interval.getDblUpi() + interval.getDblLpi()) / 2, 1e-6);
    }

    @Test
    void conErrorCeroLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> new PredictionInterval(regression(), XK, 0.0, 0.0));
    }
}

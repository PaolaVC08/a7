import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Datos pequenos que se pueden verificar a mano:
 *   x = 1, 2, 3, 4, 5   y = 2, 4, 5, 4, 5
 *   Sx = 15, Sy = 20, Sxy = 66, Sx2 = 55, Sy2 = 86
 *   beta1 = 0.6, beta0 = 2.2, r = raiz(0.6), r^2 = 0.6
 */
class RegressionTest {

    private static final double[] X = {1, 2, 3, 4, 5};
    private static final double[] Y = {2, 4, 5, 4, 5};

    private static Regression solved() {
        Regression regression = new Regression(X, Y);
        regression.computeAll();
        return regression;
    }

    @Test
    void sumaDeX() {
        assertEquals(15.0, solved().getDblSumX(), 1e-12);
    }

    @Test
    void sumaDeY() {
        assertEquals(20.0, solved().getDblSumY(), 1e-12);
    }

    @Test
    void sumaDeXPorY() {
        assertEquals(66.0, solved().getDblSumXY(), 1e-12);
    }

    @Test
    void sumaDeXAlCuadrado() {
        assertEquals(55.0, solved().getDblSumX2(), 1e-12);
    }

    @Test
    void sumaDeYAlCuadrado() {
        assertEquals(86.0, solved().getDblSumY2(), 1e-12);
    }

    @Test
    void productosXPorYDeCadaFila() {
        assertArrayEquals(new double[] {2, 8, 15, 16, 25}, solved().getDblXY(), 1e-12);
    }

    @Test
    void promedioDeX() {
        assertEquals(3.0, solved().getDblAvgX(), 1e-12);
    }

    @Test
    void promedioDeY() {
        assertEquals(4.0, solved().getDblAvgY(), 1e-12);
    }

    @Test
    void numeradorDeBeta1() {
        assertEquals(6.0, solved().getDblBeta1Numerator(), 1e-12);
    }

    @Test
    void denominadorDeBeta1() {
        assertEquals(10.0, solved().getDblBeta1Denominator(), 1e-12);
    }

    @Test
    void beta1() {
        assertEquals(0.6, solved().getDblBeta1(), 1e-12);
    }

    @Test
    void beta0() {
        assertEquals(2.2, solved().getDblBeta0(), 1e-12);
    }

    @Test
    void numeradorDeR() {
        assertEquals(30.0, solved().getDblRNumerator(), 1e-12);
    }

    @Test
    void correlacionR() {
        assertEquals(Math.sqrt(0.6), solved().getDblR(), 1e-12);
    }

    @Test
    void correlacionRCuadrada() {
        assertEquals(0.6, solved().getDblR2(), 1e-12);
    }

    @Test
    void prediccionConXkIgualASeis() {
        assertEquals(5.8, solved().computePrediction(6), 1e-12);
    }

    @Test
    void unaRectaPerfectaTieneRIgualAUno() {
        Regression line = new Regression(new double[] {1, 2, 3}, new double[] {3, 5, 7});
        line.computeAll();
        assertEquals(1.0, line.getDblR(), 1e-12);
    }

    @Test
    void unaRectaPerfectaTieneBeta1IgualADos() {
        Regression line = new Regression(new double[] {1, 2, 3}, new double[] {3, 5, 7});
        line.computeAll();
        assertEquals(2.0, line.getDblBeta1(), 1e-12);
    }

    @Test
    void unaRectaDescendenteTieneRNegativa() {
        Regression line = new Regression(new double[] {1, 2, 3}, new double[] {7, 5, 3});
        line.computeAll();
        assertEquals(-1.0, line.getDblR(), 1e-12);
    }

    @Test
    void elConstructorCopiaLosArreglos() {
        double[] x = {1, 2, 3};
        Regression regression = new Regression(x, new double[] {3, 5, 7});
        x[0] = 99;
        assertEquals(1.0, regression.getDblX()[0], 1e-12);
    }

    // ---- Validaciones ----

    @Test
    void xNuloLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Regression(null, Y));
    }

    @Test
    void yNuloLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Regression(X, null));
    }

    @Test
    void listasDeDistintoTamanoLanzanExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> new Regression(new double[] {1, 2, 3}, new double[] {1, 2}));
    }

    @Test
    void menosDeTresDatosLanzanExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> new Regression(new double[] {1, 2}, new double[] {1, 2}));
    }

    @Test
    void todosLosXIgualesLanzanExcepcion() {
        Regression same = new Regression(new double[] {5, 5, 5}, new double[] {1, 2, 3});
        assertThrows(IllegalArgumentException.class, same::computeAll);
    }

    @Test
    void todosLosYIgualesLanzanExcepcion() {
        Regression same = new Regression(new double[] {1, 2, 3}, new double[] {4, 4, 4});
        assertThrows(IllegalArgumentException.class, same::computeAll);
    }
}

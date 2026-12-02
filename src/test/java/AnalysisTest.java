import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Los 4 tests del kit. Tests 1 y 2: valores esperados del kit (Table 2).
 * Tests 3 y 4: datos propios de ejemplo; sus valores de referencia se calcularon
 * aparte con scipy. Cada prueba verifica un solo valor.
 */
class AnalysisTest {

    private static final double E = 0.0000000001;

    private static final Analysis TEST1 = solved(1);
    private static final Analysis TEST2 = solved(2);
    private static final Analysis TEST3 = solved(3);
    private static final Analysis TEST4 = solved(4);

    private static Analysis solved(int testNumber) {
        Analysis analysis = TestData.createAnalysis(testNumber, E);
        analysis.run();
        return analysis;
    }

    /** Coincide si la diferencia es menor que una millonesima del valor esperado. */
    private static double tolerance(double expected) {
        return Math.max(1e-9, Math.abs(expected) * 1e-6);
    }

    // ---- Test 1: valor esperado del kit (Table 2) ----

    @Test
    void test1Correlacion() {
        assertEquals(0.954496574, TEST1.getDblR(), tolerance(0.954496574));
    }

    @Test
    void test1RCuadrada() {
        assertEquals(0.91106371, TEST1.getDblR2(), tolerance(0.91106371));
    }

    @Test
    void test1TailArea() {
        assertEquals(1.77517e-05, TEST1.getDblTailArea(), tolerance(1.77517e-05));
    }

    @Test
    void test1Beta0() {
        assertEquals(-22.55253275, TEST1.getDblBeta0(), tolerance(-22.55253275));
    }

    @Test
    void test1Beta1() {
        assertEquals(1.727932426, TEST1.getDblBeta1(), tolerance(1.727932426));
    }

    @Test
    void test1Yk() {
        assertEquals(644.4293838, TEST1.getDblYk(), tolerance(644.4293838));
    }

    @Test
    void test1Range() {
        assertEquals(230.0017197, TEST1.getDblRange(), tolerance(230.0017197));
    }

    @Test
    void test1Upi() {
        assertEquals(874.4311035, TEST1.getDblUpi(), tolerance(874.4311035));
    }

    @Test
    void test1Lpi() {
        assertEquals(414.427664, TEST1.getDblLpi(), tolerance(414.427664));
    }

    // ---- Test 2: valor esperado del kit (Table 2) ----

    @Test
    void test2Correlacion() {
        assertEquals(0.933306898, TEST2.getDblR(), tolerance(0.933306898));
    }

    @Test
    void test2RCuadrada() {
        assertEquals(0.871061766, TEST2.getDblR2(), tolerance(0.871061766));
    }

    @Test
    void test2TailArea() {
        assertEquals(7.98203e-05, TEST2.getDblTailArea(), tolerance(7.98203e-05));
    }

    @Test
    void test2Beta0() {
        assertEquals(-4.038881575, TEST2.getDblBeta0(), tolerance(-4.038881575));
    }

    @Test
    void test2Beta1() {
        assertEquals(0.16812665, TEST2.getDblBeta1(), tolerance(0.16812665));
    }

    @Test
    void test2Yk() {
        assertEquals(60.85800528, TEST2.getDblYk(), tolerance(60.85800528));
    }

    @Test
    void test2Range() {
        assertEquals(27.55764748, TEST2.getDblRange(), tolerance(27.55764748));
    }

    @Test
    void test2Upi() {
        assertEquals(88.41565276, TEST2.getDblUpi(), tolerance(88.41565276));
    }

    @Test
    void test2Lpi() {
        assertEquals(33.3003578, TEST2.getDblLpi(), tolerance(33.3003578));
    }

    // ---- Test 3: valor de referencia calculado aparte con scipy (datos propios de ejemplo) ----

    @Test
    void test3Correlacion() {
        assertEquals(0.941358693107, TEST3.getDblR(), tolerance(0.941358693107));
    }

    @Test
    void test3RCuadrada() {
        assertEquals(0.886156189088, TEST3.getDblR2(), tolerance(0.886156189088));
    }

    @Test
    void test3TailArea() {
        assertEquals(0.0586413068932, TEST3.getDblTailArea(), tolerance(0.0586413068932));
    }

    @Test
    void test3Beta0() {
        assertEquals(89.8801198801, TEST3.getDblBeta0(), tolerance(89.8801198801));
    }

    @Test
    void test3Beta1() {
        assertEquals(0.737262737263, TEST3.getDblBeta1(), tolerance(0.737262737263));
    }

    @Test
    void test3Yk() {
        assertEquals(311.058941059, TEST3.getDblYk(), tolerance(311.058941059));
    }

    @Test
    void test3Range() {
        assertEquals(91.705837329, TEST3.getDblRange(), tolerance(91.705837329));
    }

    @Test
    void test3Upi() {
        assertEquals(402.764778388, TEST3.getDblUpi(), tolerance(402.764778388));
    }

    @Test
    void test3Lpi() {
        assertEquals(219.35310373, TEST3.getDblLpi(), tolerance(219.35310373));
    }

    // ---- Test 4: valor de referencia calculado aparte con scipy (datos propios de ejemplo) ----

    @Test
    void test4Correlacion() {
        assertEquals(0.969683350974, TEST4.getDblR(), tolerance(0.969683350974));
    }

    @Test
    void test4RCuadrada() {
        assertEquals(0.940285801155, TEST4.getDblR2(), tolerance(0.940285801155));
    }

    @Test
    void test4TailArea() {
        assertEquals(0.0303166490264, TEST4.getDblTailArea(), tolerance(0.0303166490264));
    }

    @Test
    void test4Beta0() {
        assertEquals(4.59965034965, TEST4.getDblBeta0(), tolerance(4.59965034965));
    }

    @Test
    void test4Beta1() {
        assertEquals(0.0246503496503, TEST4.getDblBeta1(), tolerance(0.0246503496503));
    }

    @Test
    void test4Yk() {
        assertEquals(11.9947552448, TEST4.getDblYk(), tolerance(11.9947552448));
    }

    @Test
    void test4Range() {
        assertEquals(2.1557930671, TEST4.getDblRange(), tolerance(2.1557930671));
    }

    @Test
    void test4Upi() {
        assertEquals(14.1505483119, TEST4.getDblUpi(), tolerance(14.1505483119));
    }

    @Test
    void test4Lpi() {
        assertEquals(9.83896217766, TEST4.getDblLpi(), tolerance(9.83896217766));
    }

    // ---- Reporte ----

    @Test
    void elReporteDelTest1IncluyeElTitulo() {
        assertTrue(TEST1.getReport().contains("TEST 1"));
    }

    @Test
    void elReporteIncluyeElPasoUnoDeCorrelacion() {
        assertTrue(TEST1.getReport().contains("PASO 1. CORRELACION"));
    }

    @Test
    void elReporteIncluyeElPasoDosDeSignificancia() {
        assertTrue(TEST1.getReport().contains("PASO 2. SIGNIFICANCIA"));
    }

    @Test
    void elReporteIncluyeElPasoTresDeRegresion() {
        assertTrue(TEST1.getReport().contains("PASO 3. REGRESION LINEAL"));
    }

    @Test
    void elReporteIncluyeElPasoCuatroDePrediccion() {
        assertTrue(TEST1.getReport().contains("PASO 4. PREDICCION MEJORADA"));
    }

    @Test
    void elReporteIncluyeElPasoCincoDelIntervalo() {
        assertTrue(TEST1.getReport().contains("PASO 5. INTERVALO DE PREDICCION AL 70%"));
    }

    @Test
    void elReporteDelTest1ExplicaQueHayEvidenciaFuerte() {
        assertTrue(TEST1.getReport().contains("evidencia fuerte"));
    }

    @Test
    void elReporteDelTest3ExplicaQueLaEvidenciaEsIntermedia() {
        assertTrue(TEST3.getReport().contains("evidencia intermedia"));
    }

    // ---- Datos de los tests ----

    @Test
    void elTest1UsaDiezProgramas() {
        assertEquals(10, TEST1.getRegression().getIntN());
    }

    @Test
    void elTest3UsaCuatroProgramas() {
        assertEquals(4, TEST3.getRegression().getIntN());
    }

    @Test
    void unNumeroDeTestInvalidoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> TestData.createAnalysis(5, E));
    }

    @Test
    void elTestCeroLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> TestData.createAnalysis(0, E));
    }
}

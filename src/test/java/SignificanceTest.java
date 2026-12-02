import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Usa r = 0.954496574 con n = 10 (Test 1 del kit). */
class SignificanceTest {

    private static final double E = 0.0000000001;
    private static final double R_TEST1 = 0.954496574;

    private static Significance solved(double r, int n) {
        Significance significance = new Significance(r, n, E);
        significance.computeAll();
        return significance;
    }

    @Test
    void elValorDeXDelTest1Es9_052736() {
        assertEquals(9.05273616, solved(R_TEST1, 10).getDblXValue(), 1e-6);
    }

    @Test
    void laProbabilidadPDelTest1Es0_499991124() {
        assertEquals(0.499991124, solved(R_TEST1, 10).getDblP(), 1e-8);
    }

    @Test
    void laTailAreaDelTest1Es1_77517E5() {
        assertEquals(1.77517E-05, solved(R_TEST1, 10).getDblTailArea(), 1e-9);
    }

    @Test
    void losGradosDeLibertadSonNMenosDos() {
        assertEquals(8, solved(R_TEST1, 10).getDof());
    }

    @Test
    void unaRNegativaDaElMismoXQueUnaPositiva() {
        double positive = solved(R_TEST1, 10).getDblXValue();
        assertEquals(positive, solved(-R_TEST1, 10).getDblXValue(), 1e-12);
    }

    @Test
    void conRIgualAUnoXCreceSinLimite() {
        assertTrue(Double.isInfinite(solved(1.0, 10).getDblXValue()));
    }

    @Test
    void conRIgualAUnoPEsLaMitadDeLaCurva() {
        assertEquals(0.5, solved(1.0, 10).getDblP(), 1e-12);
    }

    @Test
    void conRIgualAUnoLaTailAreaEsCero() {
        assertEquals(0.0, solved(1.0, 10).getDblTailArea(), 1e-12);
    }

    @Test
    void conRCeroLaTailAreaEsUno() {
        assertEquals(1.0, solved(0.0, 10).getDblTailArea(), 1e-9);
    }

    // ---- Interpretacion ----

    @Test
    void tailAreaChicaEsEvidenciaFuerte() {
        assertTrue(Significance.interpret(0.01).contains("evidencia fuerte"));
    }

    @Test
    void tailAreaIgualACeroPuntoCeroCincoEsEvidenciaFuerte() {
        assertTrue(Significance.interpret(0.05).contains("evidencia fuerte"));
    }

    @Test
    void tailAreaGrandeEsCasualidad() {
        assertTrue(Significance.interpret(0.30).contains("casualidad"));
    }

    @Test
    void tailAreaIgualACeroPuntoDosEsCasualidad() {
        assertTrue(Significance.interpret(0.20).contains("casualidad"));
    }

    @Test
    void tailAreaIntermediaNoSeAfirmaNiSeDescarta() {
        assertTrue(Significance.interpret(0.10).contains("intermedia"));
    }

    // ---- Validaciones ----

    @Test
    void conMenosDeTresDatosLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Significance(0.9, 2, E));
    }

    @Test
    void conErrorCeroLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Significance(0.9, 10, 0.0));
    }
}

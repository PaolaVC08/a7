import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class AppTest {

    private static String outFile(Path dir) {
        return dir.resolve("res.txt").toString();
    }

    private static String read(String file) throws Exception {
        return Files.readString(Path.of(file));
    }

    @Test
    void sinParametrosTerminaBien(@TempDir Path dir) {
        assertEquals(0, App.run(new String[] {}, outFile(dir)));
    }

    @Test
    void sinParametrosMuestraLosCuatroTests(@TempDir Path dir) throws Exception {
        App.run(new String[] {}, outFile(dir));
        assertEquals(4, read(outFile(dir)).split("RESULTADOS DEL TEST", -1).length - 1);
    }

    @Test
    void sinParametrosNoMarcaFallos(@TempDir Path dir) throws Exception {
        App.run(new String[] {}, outFile(dir));
        assertFalse(read(outFile(dir)).contains("FALLO"));
    }

    @Test
    void sinParametrosLosTests1Y2TienenLosDieciochoParametrosEnOk(@TempDir Path dir) throws Exception {
        App.run(new String[] {}, outFile(dir));
        assertEquals(18, read(outFile(dir)).split(" OK", -1).length - 1);
    }

    @Test
    void elTest3NoTieneValoresEsperadosDelKit(@TempDir Path dir) throws Exception {
        App.run(new String[] {"3"}, outFile(dir));
        assertTrue(read(outFile(dir)).contains("n/a"));
    }

    @Test
    void unSoloTestTerminaBien(@TempDir Path dir) {
        assertEquals(0, App.run(new String[] {"1"}, outFile(dir)));
    }

    @Test
    void unSoloTestMuestraSoloEseTest(@TempDir Path dir) throws Exception {
        App.run(new String[] {"2"}, outFile(dir));
        assertFalse(read(outFile(dir)).contains("TEST 1"));
    }

    @Test
    void unTestFueraDeRangoDaError(@TempDir Path dir) {
        assertEquals(1, App.run(new String[] {"5"}, outFile(dir)));
    }

    @Test
    void elTestCeroDaError(@TempDir Path dir) {
        assertEquals(1, App.run(new String[] {"0"}, outFile(dir)));
    }

    @Test
    void unParametroNoNumericoDaError(@TempDir Path dir) {
        assertEquals(1, App.run(new String[] {"abc"}, outFile(dir)));
    }

    @Test
    void dosParametrosDanError(@TempDir Path dir) {
        assertEquals(1, App.run(new String[] {"1", "2"}, outFile(dir)));
    }

    @Test
    void valoresMuyCercanosCoinciden() {
        assertTrue(App.matches(1.0, 1.0000001));
    }

    @Test
    void valoresDistintosNoCoinciden() {
        assertFalse(App.matches(1.0, 1.1));
    }

    @Test
    void mainConUnTestCreaElArchivoPorDefecto() {
        App.main(new String[] {"1"});
        assertTrue(Files.exists(Path.of(App.DEFAULT_OUT_FILE)));
    }
}

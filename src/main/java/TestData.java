/**
 * Datos de los 4 tests del Programa 7.
 *
 * Tests 1 y 2: Tabla 1 del kit (10 programas historicos), con xk = 386.
 * Tests 3 y 4: los programas 3 a 6 del alumno, con xk = tamano proxy estimado del programa 7.
 *
 * IMPORTANTE: los datos de los tests 3 y 4 (OWN_...) son de EJEMPLO.
 * Reemplazalos por tus datos reales (tu Project Plan Summary de cada programa).
 */
public class TestData {

    static final int NUMBER_OF_TESTS = 4;

    // ---- Tabla 1 del kit: programas 1 a 10 ----
    static final double[] HISTORICAL_PROXY =
        {130, 650, 99, 150, 128, 302, 95, 945, 368, 961};
    static final double[] HISTORICAL_ACTUAL_SIZE =
        {186, 699, 132, 272, 291, 331, 199, 1890, 788, 1601};
    static final double[] HISTORICAL_HOURS =
        {15.0, 69.9, 6.5, 22.4, 28.4, 65.9, 19.4, 198.7, 38.8, 138.2};
    /** Tamano proxy estimado para el programa 11. */
    static final double NEW_PROXY_PROGRAM_11 = 386;

    // ---- Programas 3 a 6 del alumno (DATOS DE EJEMPLO, reemplazar por los reales) ----
    static final double[] OWN_PROXY = {550, 260, 150, 180};
    static final double[] OWN_ACTUAL_SIZE = {480, 330, 140, 250};
    static final double[] OWN_HOURS = {18.0, 12.0, 9.0, 7.5};
    /** Tamano proxy estimado para el programa 7. */
    static final double NEW_PROXY_PROGRAM_7 = 300;

    /** Crea el analisis del test 1, 2, 3 o 4 (todavia sin ejecutar). */
    static Analysis createAnalysis(int testNumber, double e) {
        switch (testNumber) {
            case 1:
                return new Analysis(
                        "TEST 1: tamano proxy estimado vs tamano real (Tabla 1 del kit)",
                        "tamano proxy estimado (LOC)", "tamano real agregado y modificado (LOC)",
                        HISTORICAL_PROXY, HISTORICAL_ACTUAL_SIZE, NEW_PROXY_PROGRAM_11, e);
            case 2:
                return new Analysis(
                        "TEST 2: tamano proxy estimado vs horas reales (Tabla 1 del kit)",
                        "tamano proxy estimado (LOC)", "horas de desarrollo reales",
                        HISTORICAL_PROXY, HISTORICAL_HOURS, NEW_PROXY_PROGRAM_11, e);
            case 3:
                return new Analysis(
                        "TEST 3: tamano proxy estimado vs tamano real (programas 3 a 6)",
                        "tamano proxy estimado (LOC)", "tamano real agregado y modificado (LOC)",
                        OWN_PROXY, OWN_ACTUAL_SIZE, NEW_PROXY_PROGRAM_7, e);
            case 4:
                return new Analysis(
                        "TEST 4: tamano proxy estimado vs horas reales (programas 3 a 6)",
                        "tamano proxy estimado (LOC)", "horas de desarrollo reales",
                        OWN_PROXY, OWN_HOURS, NEW_PROXY_PROGRAM_7, e);
            default:
                throw new IllegalArgumentException(
                        "El test debe ser de 1 a " + NUMBER_OF_TESTS + ": " + testNumber);
        }
    }
}

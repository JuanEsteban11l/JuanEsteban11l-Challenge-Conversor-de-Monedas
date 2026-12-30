import org.json.JSONException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConversorTest {

    private static final String RESPUESTA = """
            {"result": "success", "base_code": "USD", "conversion_rates": {"USD": 1, "COP": 4000.5, "BRL": 5.25}}
            """;

    @Test
    void leeLaTasaDeLaMonedaPedida() {
        assertEquals(4000.5, Api.leerTasa(RESPUESTA, "COP"));
    }

    @Test
    void avisaSiLaMonedaNoExiste() {
        assertThrows(JSONException.class, () -> Api.leerTasa(RESPUESTA, "XXX"));
    }

    @Test
    void rechazaUnaOpcionQueNoEstaEnElMenu() {
        assertEquals("Opción no válida, inténtelo de nuevo.", new Conversor().convertir(9, 100));
    }

    @Test
    void aceptaDecimalesConPuntoOComa() {
        assertEquals(10.5, Main.leerMonto("10.5"));
        assertEquals(10.5, Main.leerMonto(" 10,5 "));
        assertThrows(NumberFormatException.class, () -> Main.leerMonto("diez"));
    }
}

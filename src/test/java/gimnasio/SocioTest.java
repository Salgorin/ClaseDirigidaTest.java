package gimnasio;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullSource;

import static org.junit.jupiter.api.Assertions.*;

class SocioTest {

    @ParameterizedTest(name = "numero[{0}] nombre[{1}] cuotaAlDia [{2}] -> mensaje sobre el {1}")
    @DisplayName("Un socio sin número no tiene sentido")
    @CsvSource({
            "SC-001, '', true",
    })


    void compruebaTipoMasMensajeDelSocio(String numero, String nombre, boolean cuotaAlDia){

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Socio(numero, nombre, cuotaAlDia));

        assertEquals("El socio necesita un número", ex.getMessage());
    }
}

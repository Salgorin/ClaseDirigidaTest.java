package gimnasio;

import net.bytebuddy.pool.TypePool;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.CsvSources;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class ClaseDirigidaTest {
    private ClaseDirigida spinning;
    private Socio Rafa;

    @BeforeEach
    void preparacionGimnasio() {

        spinning = new ClaseDirigida("Spinning", 2);
        Rafa = new Socio("S-001", "Rafa", true);
    }

    @Test // Prueba del documento @BeforeEach
    @DisplayName("Cada pureba parte de una clase vacia")
    void cadaPruebaParteDeCero() {
        assertEquals(2, spinning.plazasLibres());
    }

    @Test // CP-01
    @DisplayName("Un socio con la cuota al día entra si hay plaza")
    void socioConCuotaAlDíaEntra() {

        boolean inscrito = spinning.inscribir(Rafa);   //Actuar

        assertTrue(inscrito);
        assertEquals(1, spinning.plazasLibres()); //Comprobar
    }

    @Test // CP-02
    @DisplayName("Limite: el aforo no se puede superar")
    void elAforoNoPuedeSuperarse() {

        Socio Luis = new Socio("S-002", "Luis", true);
        Socio Ramiro = new Socio("S-003", "Ramiro", true);


        spinning.inscribir(Rafa);       //Actuar
        spinning.inscribir(Luis);
        spinning.inscribir(Ramiro);

        assertFalse(spinning.inscribir(Ramiro)); //Comprobar
    }

    @Test // CP-03
    @DisplayName("El mismo socio no puede inscribirse dos veces")
    void mismoSocioNoPuedeInscribirseDosVeces() {
        ClaseDirigida spinning = new ClaseDirigida("Spinning", 5); //Preparar

        Socio Rafa = new Socio("S-001", "Rafa", true);
        Socio Luis = new Socio("S-002", "Luis", true);
        Socio Ramiro = new Socio("S-003", "Ramiro", true);
        Socio Carlos = new Socio("S-004", "Carlos", true);

        spinning.inscribir(Rafa);   //Actuar
        spinning.inscribir(Rafa);
        spinning.inscribir(Luis);
        spinning.inscribir(Ramiro);
        spinning.inscribir(Carlos);


        assertTrue(spinning.estaInscrito(Rafa));
        assertFalse(spinning.inscribir(Rafa)); //Comprobar
    }


    @Test // CP-04
    @DisplayName("Un socio con la cuenta pendiente no entra")
    void socioConLaCuentaPendienteNoEntra() {

        Socio Rafa = new Socio("S-001", "Rafa", false);

        spinning.inscribir(Rafa); //Actuar

        assertFalse(Rafa.tieneCuotaAlDia());       //Comprobar
        assertFalse(spinning.inscribir(Rafa));

    }


    @Test //CP-05
    @DisplayName("Si un socio cancela se borra de la lista")
    void siSocioCancelaBorrarloDeLista() {

        spinning.inscribir(Rafa); //Actuar
        spinning.cancelar(Rafa);

        assertFalse(spinning.estaInscrito(Rafa)); //Comprobar


    }

    @Test //CP-06
    @DisplayName("Si pido el nombre de la clase me lo devuelve")
    void siPidoNombreDeLaClaseMeLoDevuelve() {

        assertEquals("Spinning", spinning.getNombre()); //Actuar y Comprobar

    }


    @ParameterizedTest(name = "un aforo de {0} no vale")
    @ValueSource(ints = {0, -1, -5})
    @DisplayName("No se pueden crear clases con aforo negativo")
    void aforoNoValidoLanzaExcepcion(int aforo) {
        assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida("Spinning", aforo));
    }

    @ParameterizedTest(name = "aforo {0} con {1} inscritos deja {2} plazas")

    @CsvSource({
            "3, 0, 3",
            "3, 1, 2",
            "3, 3, 0",
            "5, 2, 3",
            "1, 1, 0",
            "1, 0, 1",
            "10, 9, 1"
    })

    @DisplayName("Las plazas libres son el aforo menos los inscritos")
    void plazasLibresSegunInscritos(int aforo, int inscritos, int plazasEsperadas) {
        ClaseDirigida clase = new ClaseDirigida("Yoga", aforo);
        for (int i = 1; i <= inscritos; i++) {
            clase.inscribir(new Socio("S-" + i, "Socio " + i, true));
        }

        assertEquals(plazasEsperadas, clase.plazasLibres());
    }


    @ParameterizedTest(name = "el nombre [{0}] no vale")
    @ValueSource(strings = {"", " "})
    void nombreNoValidoLanzaExcepcion(String nombre) {

        assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida(nombre, 10));


    }

    @Test
    @DisplayName("El mensaje del aforo dice qué regla se ha roto")
    void mensajeDelAforoNoValido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida("Spinning", 0));

        assertEquals("El aforo debe ser mayor que cero", ex.getMessage());
    }


    @Test
    void conLosDatosMalAvisaDelNombre() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida("", 0));

        assertTrue(ex.getMessage().contains("nombre"));
    }

    @ParameterizedTest(name = "nombre [{0}] y aforo {1} -> mensaje sobre el {2}")
    @CsvSource({
            "Spinning,  0, aforo",
            "Spinning, -3, aforo",
            "'',        5, nombre",
            "'   ',     5, nombre",
    })
    void cadaDatoNoValidoTieneSuMensaje(String nombre, int aforo, String fragmentoEsperado) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida(nombre, aforo));

        assertTrue(ex.getMessage().contains(fragmentoEsperado), "el mensaje tendria que hablar de" + ex.getMessage() + ", y dice: " + fragmentoEsperado);
    }


@Test
@DisplayName("Un socio con la cuota sin pagar no entra en las clases")

void socioSinCuotaNoEntra(){
    Socio Rafael = new Socio ("S-002,", "Rafa", false);
        boolean inscrito = spinning.inscribir(Rafael);
        assertFalse(inscrito);
        assertEquals(1, spinning.plazasLibres());
}
}






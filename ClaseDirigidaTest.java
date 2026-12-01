package gimnasio;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClaseDirigidaTest {

    @Test // CP-01
    @DisplayName("Un socio con la cuota al día entra si hay plaza")

    void socioConCuotaAlDíaEntra(){
        ClaseDirigida spinning = new ClaseDirigida("Spinning", 2);      //Preparar

        Socio Lucia = new Socio ("S-001", "Lucia", true);

        boolean inscrito = spinning.inscribir(Lucia);       //Actuar

        assertTrue(inscrito);
        assertEquals(1, spinning.plazasLibres()); //Comprobar
    }

    @Test // CP-02
    @DisplayName("Limite: el aforo no se puede superar")

    void elAforoNoPuedeSuperarse(){
        ClaseDirigida spinning = new ClaseDirigida("Spinning", 2);  //Preparar

        Socio Rafa = new Socio ("S-001", "Rafa", true);
        Socio Luis = new Socio ("S-002", "Luis", true);
        Socio Ramiro = new Socio ("S-003", "Ramiro", true);


        spinning.inscribir(Rafa);       //Actuar
        spinning.inscribir(Luis);
        spinning.inscribir(Ramiro);

        assertFalse(spinning.inscribir(Ramiro)); //Comprobar
    }

    @Test // CP-03
    @DisplayName("El mismo socio no puede inscribirse dos veces")

    void mismoSocioNoPuedeInscribirseDosVeces(){
        ClaseDirigida spinning = new ClaseDirigida("Spinning", 5); //Preparar

        Socio Rafa = new Socio ("S-001", "Rafa", true);
        Socio Luis = new Socio ("S-002", "Luis", true);
        Socio Ramiro = new Socio ("S-003", "Ramiro", true);
        Socio Carlos = new Socio ("S-004", "Carlos", true);

        spinning.inscribir(Rafa);       //Actuar
        spinning.inscribir(Luis);
        spinning.inscribir(Ramiro);
        spinning.inscribir(Carlos);
        spinning.inscribir(Rafa);

        assertTrue(spinning.estaInscrito(Rafa));
        assertFalse(spinning.inscribir(Rafa)); //Comprobar
    }


        @Test // CP-04
        @DisplayName("Un socio con la cuenta pendiente no entra")

        void socioConLaCuentaPendienteNoEntra(){
            ClaseDirigida spinning = new ClaseDirigida("Spinning", 5); //Preparar

             Socio Rafa = new Socio ("S-001", "Rafa", false);

             spinning.inscribir(Rafa); //Actuar

             assertFalse(Rafa.tieneCuotaAlDia());       //Comprobar
             assertFalse(spinning.inscribir(Rafa));

    }


        @Test //CP-05
        @DisplayName("Si un socio cancela se borra de la lista")

        void siSocioCancelaBorrarloDeLista(){
            ClaseDirigida spinning = new ClaseDirigida("Spinning", 5); //Preparar

            Socio Rafa = new Socio ("S-001", "Rafa", true);

            spinning.inscribir(Rafa); //Actuar
            spinning.cancelar(Rafa);

            assertFalse(spinning.estaInscrito(Rafa)); //Comprobar


        }

        @Test //CP-06
        @DisplayName("Si pido el nombre de la clase me lo devuelve")

        void siPidoNombreDeLaClaseMeLoDevuelve(){
            ClaseDirigida spinning = new ClaseDirigida("Spinning", 5); //Preparar


            assertEquals("Spinning", spinning.getNombre());

        }
}

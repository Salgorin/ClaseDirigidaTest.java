package cuenta;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CuentaAhorroTest {

    @Test
    void alIngresarElSaldoAumenta() {
        CuentaAhorro cuenta = new CuentaAhorro("Rafa", 100);
        cuenta.ingresar(200);
        assertEquals(300, cuenta.getSaldo());
    }

    @Test
    void alCrearCuentaSaldoNegativo() {

        assertThrows(IllegalArgumentException.class, () -> new CuentaAhorro("Rafa", -100));

    }

    @Test
    void alIngresarSaldoNegativo() {
        CuentaAhorro cuenta = new CuentaAhorro("Rafa", 100);
        assertThrows(IllegalArgumentException.class, () -> cuenta.ingresar(0));

    }

    @Test
    void getTitularRetornaTitular() {
        CuentaAhorro cuenta = new CuentaAhorro("Rafa", 100);
        cuenta.getTitular();
        assertEquals("Rafa", cuenta.getTitular());

    }

    @Test
    void retirarSiHaySaldo() {
        CuentaAhorro cuenta = new CuentaAhorro("Rafa", 100);
        cuenta.retirar(70);
        assertEquals(30, cuenta.getSaldo());

    }

    @Test
    void retirarSiSaldoNegativo() {
        CuentaAhorro cuenta = new CuentaAhorro("Rafa", 100);
        assertThrows(IllegalArgumentException.class, () -> cuenta.retirar(-10));
    }


    @Test
    void retirarMasQueElSaldo() {
        CuentaAhorro cuenta = new CuentaAhorro("Rafa", 100);
        boolean retirado = cuenta.retirar(500);
        assertFalse(retirado);
    }

    @Test
    void comprobacionToString(){
        CuentaAhorro cuenta = new CuentaAhorro("Rafa", 100);
        assertEquals("Rafa: 100.0 euros", cuenta.toString());
    }
}



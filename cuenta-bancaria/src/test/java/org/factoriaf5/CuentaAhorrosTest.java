package org.factoriaf5;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class CuentaAhorrosTest {

    @Test
    void cuentaConSaldoSuficienteEstaActiva() {
        CuentaAhorros cuenta = new CuentaAhorros(10000, 12);

        assertTrue(cuenta.isActiva());
    }
}
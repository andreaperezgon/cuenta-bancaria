package org.factoriaf5;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class CuentaAhorrosTest {

    @Test
    void cuentaConSaldoSuficienteEstaActiva() {
        CuentaAhorros cuenta = new CuentaAhorros(10000, 12);

        assertTrue(cuenta.isActiva());
    }
    @Test
void cuentaConSaldoInsuficienteEstaInactiva() {
    CuentaAhorros cuenta = new CuentaAhorros(5000, 12);

    assertFalse(cuenta.isActiva());
}
}
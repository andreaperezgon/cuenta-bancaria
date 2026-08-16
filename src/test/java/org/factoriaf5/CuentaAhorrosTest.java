package org.factoriaf5;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
@Test
void cuentaActivaPermiteConsignar() {
    CuentaAhorros cuenta = new CuentaAhorros(10000, 12);

    cuenta.consignar(2000);

    assertEquals(12000, cuenta.saldo);
}
@Test
void cuentaInactivaNoPermiteConsignar() {
    CuentaAhorros cuenta = new CuentaAhorros(5000, 12);

    cuenta.consignar(2000);

    assertEquals(5000, cuenta.saldo);
}
@Test
void cuentaActivaPermiteRetirar() {
    CuentaAhorros cuenta = new CuentaAhorros(15000, 12);

    cuenta.retirar(2000);

    assertEquals(13000, cuenta.saldo);
}
@Test
void cuentaInactivaNoPermiteRetirar() {
    CuentaAhorros cuenta = new CuentaAhorros(5000, 12);

    cuenta.retirar(1000);

    assertEquals(5000, cuenta.saldo);
}
@Test
void cobraComisionPorRetirosAdicionales() {
    CuentaAhorros cuenta = new CuentaAhorros(20000, 0);

    cuenta.retirar(1000);
    cuenta.retirar(1000);
    cuenta.retirar(1000);
    cuenta.retirar(1000);
    cuenta.retirar(1000);
    cuenta.retirar(1000);

    cuenta.extractoMensual();

    assertEquals(2000, cuenta.comisionMensual);
    assertEquals(12000, cuenta.saldo);
}
}
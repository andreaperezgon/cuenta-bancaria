package org.factoriaf5;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CuentaTest {

    @Test
    void consignarAumentaElSaldo() {
        Cuenta cuenta = new Cuenta(1000, 12);

        cuenta.consignar(500);

        assertEquals(1500, cuenta.saldo);
    }
    @Test
void retirarReduceElSaldo() {
    Cuenta cuenta = new Cuenta(1000, 12);

    cuenta.retirar(400);

    assertEquals(600, cuenta.saldo);
}
@Test
void noPermiteRetirarMasDineroQueElSaldo() {
    Cuenta cuenta = new Cuenta(1000, 12);

    cuenta.retirar(1500);

    assertEquals(1000, cuenta.saldo);
}
@Test
void calculaInteresMensual() {
    Cuenta cuenta = new Cuenta(10000, 12);

    cuenta.calcularInteresMensual();

    assertEquals(10100, cuenta.saldo);
}
@Test
void extractoMensualActualizaElSaldo() {
    Cuenta cuenta = new Cuenta(10000, 12);
    cuenta.comisionMensual = 1000;

    cuenta.extractoMensual();

    assertEquals(9090, cuenta.saldo);
}
}
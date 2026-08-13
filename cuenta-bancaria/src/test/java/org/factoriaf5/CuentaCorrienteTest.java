package org.factoriaf5;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CuentaCorrienteTest {

    @Test
    void retirarMasQueElSaldoGeneraSobregiro() {
        CuentaCorriente cuenta = new CuentaCorriente(5000, 12);

        cuenta.retirar(8000);

        assertEquals(0, cuenta.saldo);
        assertEquals(3000, cuenta.getSobregiro());
    }
    @Test
void consignarReduceElSobregiro() {
    CuentaCorriente cuenta = new CuentaCorriente(5000, 12);

    cuenta.retirar(8000);
    cuenta.consignar(2000);

    assertEquals(1000, cuenta.getSobregiro());
    assertEquals(0, cuenta.saldo);
}
@Test
void consignacionSuperiorAlSobregiroAumentaSaldo() {
    CuentaCorriente cuenta = new CuentaCorriente(5000, 12);

    cuenta.retirar(8000);
    cuenta.consignar(5000);

    assertEquals(0, cuenta.getSobregiro());
    assertEquals(2000, cuenta.saldo);
}
@Test
void retirarDentroDelSaldoNoGeneraSobregiro() {
    CuentaCorriente cuenta = new CuentaCorriente(5000, 12);

    cuenta.retirar(2000);

    assertEquals(3000, cuenta.saldo);
    assertEquals(0, cuenta.getSobregiro());
}
}
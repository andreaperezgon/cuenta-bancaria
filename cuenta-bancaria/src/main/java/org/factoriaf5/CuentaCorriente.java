package org.factoriaf5;

public class CuentaCorriente extends Cuenta {

    private float sobregiro;

    public CuentaCorriente(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
        this.sobregiro = 0;
    }
}
@Override
public void retirar(float cantidad) {
    if (cantidad <= saldo) {
        saldo -= cantidad;
    } else {
        float diferencia = cantidad - saldo;
        saldo = 0;
        sobregiro += diferencia;
    }

    numeroRetiros++;
}
package org.factoriaf5;

public class CuentaAhorros extends Cuenta {

    private boolean activa;

    public CuentaAhorros(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
        this.activa = saldo >= 10000;
    }
}
@Override
public void consignar(float cantidad) {
    if (activa) {
        super.consignar(cantidad);
    }
}
@Override
public void retirar(float cantidad) {
    if (activa) {
        super.retirar(cantidad);
    }
}
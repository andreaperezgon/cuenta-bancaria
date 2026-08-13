package org.factoriaf5;

public class CuentaCorriente extends Cuenta {

    private float sobregiro;
    public float getSobregiro() {
    return sobregiro;
}

    public CuentaCorriente(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
        this.sobregiro = 0;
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
@Override
public void consignar(float cantidad) {
    if (sobregiro > 0) {
        if (cantidad >= sobregiro) {
            cantidad -= sobregiro;
            sobregiro = 0;
            super.consignar(cantidad);
        } else {
            sobregiro -= cantidad;
            numeroConsignaciones++;
        }
    } else {
        super.consignar(cantidad);
    }
}
@Override
public void extractoMensual() {
    super.extractoMensual();
}
@Override
public void imprimir() {
    System.out.println("Saldo: " + saldo);
    System.out.println("Comisión mensual: " + comisionMensual);
    System.out.println("Número de transacciones: "
            + (numeroConsignaciones + numeroRetiros));
    System.out.println("Sobregiro: " + sobregiro);
}
}
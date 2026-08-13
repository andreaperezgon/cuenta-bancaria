package org.factoriaf5;

public class CuentaAhorros extends Cuenta {

    private boolean activa;
    public boolean isActiva() {
    return activa;
}

    public CuentaAhorros(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
        this.activa = saldo >= 10000;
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
@Override
public void extractoMensual() {
    if (numeroRetiros > 4) {
        comisionMensual += (numeroRetiros - 4) * 1000;
    }

    super.extractoMensual();

    activa = saldo >= 10000;
}
@Override
public void imprimir() {
    System.out.println("Saldo: " + saldo);
    System.out.println("Comisión mensual: " + comisionMensual);
    System.out.println("Número de transacciones: "
            + (numeroConsignaciones + numeroRetiros));
}
}

package com.laura.banco.controlador;

import com.laura.banco.modelo.Cuenta;

public class ControladorCuenta {

    private final Cuenta cuenta;

    public ControladorCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public double consultarSaldo() {
        return cuenta.getSaldo();
    }

    public String obtenerDatos() {
        return cuenta.toString();
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laura.proyecto3_banco;

import com.laura.banco.modelo.Corriente;
import com.laura.banco.controlador.ControladorCuenta;
import com.laura.banco.vista.VistaCuenta;

public class AppBanco {

    public static void main(String[] args) {

        Corriente cuenta = new Corriente("001", "Angel", 1000, 500);

        ControladorCuenta controlador = new ControladorCuenta(cuenta);

        new VistaCuenta(controlador);
    }
}
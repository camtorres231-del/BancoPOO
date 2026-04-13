/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laura.banco.modelo;

public class Corriente extends Cuenta {

    private final double sobregiro;

    public Corriente(String numero, String dueno, double saldo, double sobregiro) {
        super(numero, dueno, saldo);
        this.sobregiro = sobregiro;
    }

    @Override
    public void retirar(double monto) {
        if (saldo + sobregiro >= monto) {
            saldo -= monto;
        } else {
            System.out.println("Excede el sobregiro");
        }
    }
}
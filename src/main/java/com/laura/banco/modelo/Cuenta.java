/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laura.banco.modelo;

public class Cuenta {

    protected String numero;
    protected String dueno;
    protected double saldo;

    public Cuenta(String numero, String dueno, double saldo) {
        this.numero = numero;
        this.dueno = dueno;
        this.saldo = saldo;
    }

    public void consignar(double monto) {
        saldo += monto;
    }

    public void retirar(double monto) {
        if (saldo >= monto) {
            saldo -= monto;
        } else {
            System.out.println("Fondos insuficientes");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public String mostrarDatos() {
        return "Cuenta: " + numero + " | Dueño: " + dueno + " | Saldo: " + saldo;
    }
}
package com.laura.banco.vista;

import javax.swing.*;
import com.laura.banco.controlador.ControladorCuenta;

public class VistaCuenta extends JFrame {

    public VistaCuenta(ControladorCuenta controlador) {
        setTitle("Banco");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new java.awt.FlowLayout());

        JButton btnSaldo = new JButton("Ver Saldo");
        btnSaldo.addActionListener(e -> {
            double saldo = controlador.consultarSaldo();
            JOptionPane.showMessageDialog(null, "Saldo: $" + saldo);
        });

        JButton btnDatos = new JButton("Mostrar Datos");
        btnDatos.addActionListener(e -> {
            String datos = controlador.obtenerDatos();
            JOptionPane.showMessageDialog(null, datos);
        });

        add(btnSaldo);
        add(btnDatos);
        setVisible(true);
    }
}
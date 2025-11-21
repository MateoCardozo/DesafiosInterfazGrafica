/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cardozomateodesafio6;

/**
 *
 * @author Hp
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Ejercicio1Calculadora extends JFrame {

    private JTextField txtResultado;
    private double num1 = 0;
    private String operador = "";

    public Ejercicio1Calculadora() {
        setTitle("Calculadora Simple");
        setSize(300, 400);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Campo de resultado
        txtResultado = new JTextField();
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Arial", Font.BOLD, 22));
        add(txtResultado, BorderLayout.NORTH);

        // Panel números
        JPanel panelNumeros = new JPanel(new GridLayout(4, 3));
        for (int i = 1; i <= 9; i++) agregarBtnNumero(panelNumeros, String.valueOf(i));
        agregarBtnNumero(panelNumeros, "0");
        agregarBotonIgual(panelNumeros);  // AGREGAMOS "="
        add(panelNumeros, BorderLayout.CENTER);

        // Panel operaciones
        JPanel panelOps = new JPanel(new GridLayout(1, 4));
        agregarOperacion(panelOps, "+");
        agregarOperacion(panelOps, "-");
        agregarOperacion(panelOps, "*");
        agregarOperacion(panelOps, "/");
        add(panelOps, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void agregarBtnNumero(JPanel panel, String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Arial", Font.BOLD, 20));
        btn.addActionListener(e -> txtResultado.setText(txtResultado.getText() + texto));
        panel.add(btn);
    }

    private void agregarOperacion(JPanel panel, String op) {
        JButton btn = new JButton(op);
        btn.setFont(new Font("Arial", Font.BOLD, 20));

        btn.addActionListener(e -> {
            if (!txtResultado.getText().isEmpty()) {
                num1 = Double.parseDouble(txtResultado.getText());
                operador = op;
                txtResultado.setText("");
            }
        });

        panel.add(btn);
    }

    // 👉 BOTÓN "="
    private void agregarBotonIgual(JPanel panel) {
        JButton btn = new JButton("=");
        btn.setFont(new Font("Arial", Font.BOLD, 20));

        btn.addActionListener(e -> calcular());

        panel.add(btn);
    }

    private void calcular() {
        try {
            double num2 = Double.parseDouble(txtResultado.getText());
            double resultado = 0;

            switch (operador) {
                case "+": resultado = num1 + num2; break;
                case "-": resultado = num1 - num2; break;
                case "*": resultado = num1 * num2; break;
                case "/":
                    if (num2 == 0) {
                        txtResultado.setText("Error");
                        return;
                    }
                    resultado = num1 / num2;
                    break;
            }

            txtResultado.setText(String.valueOf(resultado));

        } catch (Exception ex) {
            txtResultado.setText("Error");
        }
    }

    public static void main(String[] args) {
        new Ejercicio1Calculadora();
    }
}

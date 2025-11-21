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

public class Ejercicio2Fuente extends JFrame {

    public Ejercicio2Fuente() {
        setTitle("Cambiar Tamaño de Fuente");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JLabel lblTexto = new JLabel("Texto de ejemplo");
        add(lblTexto);

        Integer[] tamanos = {12, 14, 16, 18, 20};
        JComboBox<Integer> cbo = new JComboBox<>(tamanos);
        cbo.addActionListener(e -> {
            int size = (int) cbo.getSelectedItem();
            lblTexto.setFont(new Font("Arial", Font.PLAIN, size));
        });

        add(cbo);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Ejercicio2Fuente();
    }
}

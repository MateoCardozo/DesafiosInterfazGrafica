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

public class Ejercicio4Edad {

    public static void main(String[] args) {

        try {
            String input = JOptionPane.showInputDialog("Ingresa tu edad:");
            int edad = Integer.parseInt(input);

            if (edad < 18) {
                JOptionPane.showMessageDialog(null, "❌ No podés ingresar, sos menor.");
            } else {
                JOptionPane.showMessageDialog(null, "✅ Bienvenido al sistema!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "⚠ Error: Debes escribir un número válido.");
        }
    }
}

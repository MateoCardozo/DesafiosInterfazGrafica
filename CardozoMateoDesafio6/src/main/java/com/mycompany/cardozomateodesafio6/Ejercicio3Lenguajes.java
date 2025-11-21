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
import java.awt.event.*;

public class Ejercicio3Lenguajes extends JFrame {

    public Ejercicio3Lenguajes() {
        setTitle("Selector de Lenguajes");
        setSize(300, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] lenguajes = {"Java", "Python", "C++", "JavaScript", "C#", "Go"};
        JList<String> lista = new JList<>(lenguajes);
        add(new JScrollPane(lista));

        lista.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    String lang = lista.getSelectedValue();
                    JOptionPane.showMessageDialog(null, info(lang));
                }
            }
        });

        setVisible(true);
    }

    private String info(String lang) {
        switch (lang) {
            case "Java": return "Java: Orientado a objetos, multiplataforma.";
            case "Python": return "Python: Fácil, muy usado en IA.";
            case "C++": return "C++: Rápido, uso en videojuegos.";
            case "JavaScript": return "JS: Lenguaje del navegador.";
            case "C#": return "C#: Usado en .NET y Unity.";
            default: return "Lenguaje interesante.";
        }
    }

    public static void main(String[] args) {
        new Ejercicio3Lenguajes();
    }
}
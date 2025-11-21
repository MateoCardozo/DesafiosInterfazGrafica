/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cardozomateodesafio3;

/**
 *
 * @author Hp
 */
public class JugadorExperto extends Jugador {

    public JugadorExperto(String nombre) {
        super(nombre, 500);
    }

    @Override
    public int calcularApuesta() {
        return (int)(getDinero() * 0.20);
    }

    @Override
    public String obtenerTipoJugador() {
        return "Experto";
    }
}
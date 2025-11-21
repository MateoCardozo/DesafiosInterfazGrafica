/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cardozomateodesafio3;

/**
 *
 * @author Hp
 */
public class JugadorVIP extends Jugador {
    private boolean rerollDisponible = true;

    public JugadorVIP(String nombre) {
        super(nombre, 800);
    }

    @Override
    public int calcularApuesta() {
        return (int)(getDinero() * 0.30);
    }

    @Override
    public String obtenerTipoJugador() {
        return "VIP";
    }

    public boolean puedeReroll() {
        return rerollDisponible;
    }

    public void usarReroll() {
        rerollDisponible = false;
    }
}
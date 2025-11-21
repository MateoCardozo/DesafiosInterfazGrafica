/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cardozomateodesafio3;

/**
 *
 * @author Hp
 */
public abstract class Jugador {
    private String nombre;
    private double dinero;
    private int partidasGanadas;

    public Jugador(String nombre, double dineroInicial) {
        this.nombre = nombre;
        this.dinero = dineroInicial;
        this.partidasGanadas = 0;
    }

    public String getNombre() { return nombre; }
    public double getDinero() { return dinero; }
    public int getPartidasGanadas() { return partidasGanadas; }

    public void ganar(double cantidad) {
        dinero += cantidad;
    }

    public void perder(double cantidad) {
        dinero -= cantidad;
        if (dinero < 0) dinero = 0;
    }

    public void sumarVictoria() {
        partidasGanadas++;
    }

    public abstract int calcularApuesta();
    public abstract String obtenerTipoJugador();
}

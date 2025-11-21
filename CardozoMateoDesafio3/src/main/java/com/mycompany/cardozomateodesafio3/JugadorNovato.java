/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cardozomateodesafio3;

/**
 *
 * @author Hp
 */
public class JugadorNovato extends Jugador {

    public JugadorNovato(String nombre) {
        super(nombre, 300); 
    }

    @Override
    public int calcularApuesta() {
        return 50; 
    }

    @Override
    public String obtenerTipoJugador() {
        return "Novato";
    }
}

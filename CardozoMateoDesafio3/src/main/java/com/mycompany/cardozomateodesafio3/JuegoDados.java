/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cardozomateodesafio3;

/**
 *
 * @author Hp
 */
import java.util.*;

public class JuegoDados {

    public Map<Jugador, Integer> jugarRonda(List<Jugador> jugadores) {
        Dado d1 = new Dado();
        Dado d2 = new Dado();
        Map<Jugador, Integer> resultados = new HashMap<>();

        for (Jugador j : jugadores) {
            int t1 = d1.tirar();
            int t2 = d2.tirar();
            int total = t1 + t2;

            
            if (j instanceof JugadorVIP vip && vip.puedeReroll()) {
                int nuevoT1 = d1.tirar();
                int nuevoT2 = d2.tirar();
                int nuevoTotal = nuevoT1 + nuevoT2;

                if (nuevoTotal > total) {  
                    total = nuevoTotal;
                }

                vip.usarReroll();
            }

            resultados.put(j, total);
        }

        return resultados;
    }
}
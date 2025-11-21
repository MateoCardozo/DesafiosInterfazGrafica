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

public class Casino {
    private List<Jugador> jugadores = new ArrayList<>();
    private JuegoDados juego = new JuegoDados();

    public void agregarJugador(Jugador j) {
        jugadores.add(j);
    }

    public Jugador crearJugador(String nombre, int tipo) {
        return switch (tipo) {
            case 1 -> new JugadorNovato(nombre);
            case 2 -> new JugadorExperto(nombre);
            case 3 -> new JugadorVIP(nombre);
            default -> null;
        };
    }

    public void jugar() {
        System.out.println("\n--- COMIENZA EL JUEGO (3 rondas) ---\n");

        for (int ronda = 1; ronda <= 3; ronda++) {
            System.out.println("===== RONDA " + ronda + " =====");

            
            if (jugadores.stream().anyMatch(j -> j.getDinero() <= 0)) {
                System.out.println("Un jugador se quedó sin dinero. Fin del juego.");
                return;
            }

            Map<Jugador, Integer> resultados = juego.jugarRonda(jugadores);

            
            Map<Jugador, Integer> apuestas = new HashMap<>();
            int pozo = 0;
            for (Jugador j : jugadores) {
                int ap = j.calcularApuesta();
                if (ap > j.getDinero()) ap = (int) j.getDinero();

                apuestas.put(j, ap);
                j.perder(ap);
                pozo += ap;

                System.out.println(j.getNombre() + " (" + j.obtenerTipoJugador() + ") apuesta " + ap);
            }

            
            for (Jugador j : resultados.keySet()) {
                System.out.println(j.getNombre() + " tiró " + resultados.get(j));
            }

            
            int max = Collections.max(resultados.values());

            List<Jugador> ganadores = new ArrayList<>();
            for (Jugador j : resultados.keySet()) {
                if (resultados.get(j) == max) {
                    ganadores.add(j);
                }
            }

            double premio = pozo / ganadores.size();

            for (Jugador g : ganadores) {
                g.ganar(premio);
                g.sumarVictoria();
            }

            System.out.println("Ganadores: ");
            ganadores.forEach(g ->
                System.out.println(" → " + g.getNombre() + " gana $" + premio)
            );
            System.out.println();
        }

        System.out.println("--- FIN DEL JUEGO ---");
        System.out.println("\nMarcador final:");
        for (Jugador j : jugadores) {
            System.out.println(j.getNombre() + ": $" + j.getDinero() + " - Victorias: " + j.getPartidasGanadas());
        }
    }
}

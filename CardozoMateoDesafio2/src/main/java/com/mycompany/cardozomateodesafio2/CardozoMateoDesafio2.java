/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cardozomateodesafio2;

import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

public class CardozoMateoDesafio2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("🎲 ¡Bienvenidos al Juego de Dados!");
        System.out.println("Elige modo de juego:");
        System.out.println("1. Número de rondas normal");
        System.out.println("2. Mejor de 3 partidas");
        System.out.print("Opción: ");
        int opcion = scanner.nextInt();

        int rondas = 0;
        if (opcion == 1) {
            System.out.print("¿Cuántas rondas quieren jugar?: ");
            rondas = scanner.nextInt();
        } else if (opcion == 2) {
            rondas = 3;
            System.out.println("Se jugará Mejor de 3 partidas");
        } else {
            System.out.println("Opción inválida. Se jugará 3 rondas por defecto.");
            rondas = 3;
        }

        ArrayList<Integer> historialJ1 = new ArrayList<>();
        ArrayList<Integer> historialJ2 = new ArrayList<>();

        int ganadasJ1 = 0;
        int ganadasJ2 = 0;
        int empates = 0;

        int[] histograma = new int[13];

        for (int i = 1; i <= rondas; i++) {
            int dado1J1 = random.nextInt(6) + 1;
            int dado2J1 = random.nextInt(6) + 1;
            int sumaJ1 = dado1J1 + dado2J1;

            int dado1J2 = random.nextInt(6) + 1;
            int dado2J2 = random.nextInt(6) + 1;
            int sumaJ2 = dado1J2 + dado2J2;

            historialJ1.add(sumaJ1);
            historialJ2.add(sumaJ2);

            histograma[sumaJ1]++;
            histograma[sumaJ2]++;

            if (sumaJ1 > sumaJ2) {
                ganadasJ1++;
                System.out.println("Ronda " + i + ": Jugador 1 gana con " + sumaJ1 + " contra " + sumaJ2);
            } else if (sumaJ2 > sumaJ1) {
                ganadasJ2++;
                System.out.println("Ronda " + i + ": Jugador 2 gana con " + sumaJ2 + " contra " + sumaJ1);
            } else {
                empates++;
                System.out.println("Ronda " + i + ": Empate con " + sumaJ1);
            }

            if (opcion == 2 && (ganadasJ1 == 2 || ganadasJ2 == 2)) {
                System.out.println("Se alcanzó el ganador del Mejor de 3");
                break;
            }
        }

        int sumaTotalJ1 = 0;
        int sumaTotalJ2 = 0;
        int mayorJ1 = 0;
        int mayorJ2 = 0;

        for (int puntos : historialJ1) {
            sumaTotalJ1 += puntos;
            if (puntos > mayorJ1) mayorJ1 = puntos;
        }
        for (int puntos : historialJ2) {
            sumaTotalJ2 += puntos;
            if (puntos > mayorJ2) mayorJ2 = puntos;
        }

        double promedioJ1 = historialJ1.isEmpty() ? 0 : (double) sumaTotalJ1 / historialJ1.size();
        double promedioJ2 = historialJ2.isEmpty() ? 0 : (double) sumaTotalJ2 / historialJ2.size();

        System.out.println("\n📊 Resultados Finales:");
        System.out.println("Jugador 1 ganó " + ganadasJ1 + " rondas");
        System.out.println("Jugador 2 ganó " + ganadasJ2 + " rondas");
        System.out.println("Empates: " + empates);
        System.out.println("Promedio de puntos J1: " + promedioJ1);
        System.out.println("Promedio de puntos J2: " + promedioJ2);
        System.out.println("Mayor tirada J1: " + mayorJ1);
        System.out.println("Mayor tirada J2: " + mayorJ2);
        System.out.println("Historial J1: " + historialJ1);
        System.out.println("Historial J2: " + historialJ2);

        System.out.println("\n📊 Histograma de resultados (sumas de dados):");
        for (int i = 2; i <= 12; i++) {
            System.out.println(i + ": " + histograma[i] + " veces");
        }

        scanner.close();
    }
}

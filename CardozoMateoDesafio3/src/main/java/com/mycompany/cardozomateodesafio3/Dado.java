/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cardozomateodesafio3;

/**
 *
 * @author Hp
 */
import java.util.Random;

public class Dado {
    private Random random = new Random();

    public int tirar() {
        return random.nextInt(6) + 1;
    }
}
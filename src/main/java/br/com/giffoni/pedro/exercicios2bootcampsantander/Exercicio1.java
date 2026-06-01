/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.giffoni.pedro.exercicios2bootcampsantander;

import java.util.Scanner;

/**
 *
 * @author Pedro
 */
public class Exercicio1 {
    public void executarExercicio1(){
        Scanner input = new Scanner(System.in);
        
        System.out.println("-------------TABUADA---------------");
        System.out.println("Escreva um numero positivo: ");
        var number = input.nextInt();
        
        for (int i = 0; i <= 10; i++) {
            var result = i * number;
            
            
            System.out.println("Número " + number + " x " + i + " = " + result);
            
            
        }
            System.out.println("-----------------------");
            System.out.println("Retornando ao menu..");
            System.out.println("");
    }
    
}

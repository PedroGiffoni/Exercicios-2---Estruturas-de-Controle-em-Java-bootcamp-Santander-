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
public class Exercicio2 {
    public void executarExercicio2(){
        Scanner input = new Scanner(System.in);
        
        System.out.println("Escreva sua altura: ");
        var altura = input.nextDouble();
        System.out.println("Escreva seu peso: ");
        var peso = input.nextDouble();
        
        var imc = peso / (altura * altura);
        
        if (imc <= 18.5) {
        System.out.println("Seu IMC é " + imc + " e você está Abaixo do peso");
        } else if (imc > 18.6 && imc < 24.9 ){
            System.out.println("Seu IMC é " + imc + " e você está no peso ideal");    
            } else if (imc > 25 && imc < 29.9 ){
            System.out.println("Seu IMC é " + imc + " e você está levemente acima do peso");
                }else if (imc > 30 && imc < 34.9 ){
                System.out.println("Seu IMC é " + imc + " e você está com obesidade Grau I");
                    }else if (imc > 35 && imc < 39.9 ){
                    System.out.println("Seu IMC é " + imc + " e você está com Obesidade Grau II (Severa)");
                        }else if (imc >= 40 ){
                        System.out.println("Seu IMC é " + imc + " e você está com obesidade Grau III (Mórbida)");
                            }
        System.out.println("--------------------------");
        System.out.println("Retornando ao menu...");
        System.out.println("--------------------------");
        System.out.println("");
        System.out.println("");
    }
}

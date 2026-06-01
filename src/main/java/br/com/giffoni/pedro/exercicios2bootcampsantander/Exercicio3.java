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
public class Exercicio3 {
    public void executarExercicio3(){
        Scanner input = new Scanner(System.in);
        
        System.out.println("Escreva um número: ");
        var number1 = input.nextInt();
        System.out.println("Escreva um número maior que o primeiro");
        var number2 = input.nextInt();
        int opcao;
        
        while (number2 <= number1) {
            System.out.println("XXX Erro!! XXX");
            System.out.print("Digite um número maior que o primeiro: ");
            number2 = input.nextInt();
        }  
        System.out.println("\nEscolha uma opção:");
        System.out.println("1 - Par");
        System.out.println("2 - Ímpar");
        System.out.print("Opção: ");
        opcao = input.nextInt();
        System.out.println("\nResultado:");
        
        if (opcao == 1) {

            for (int i = number2; i >= number1; i--) {
                if (i % 2 == 0) {
                    System.out.println(i);
                }
            }

        } else if (opcao == 2) {

            for (int i = number2; i >= number1; i--) {
                if (i % 2 != 0) {
                    System.out.println(i);
                }
            }

        } else {

            System.out.println("Opção inválida!");

        }
        System.out.println("------------------------");
        System.out.println("Retornando para o menu..");
        System.out.println("------------------------");
        System.out.println("");

    }
}

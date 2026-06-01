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
public class Exercicio4 {
    public void executarExercicio4(){
        Scanner input = new Scanner(System.in);
        
        System.out.println("Escreva um numero: ");
        var number = input.nextInt();
        
        while(true) {
            System.out.println("Informe um numero maior que o primeiro: ");
            var toVerify = input.nextInt();
            if (toVerify < number) {
                System.out.println("XXX Erro!! XXX");
                continue;
            }
        var result = toVerify % number;
            System.out.println(number + " / " + toVerify + " = " + result);
            if (result != 0) {
                System.out.println("Numero impar, o programa sera encerrado!");
                System.out.println("Retornando ao menu...");
                break;
            }
        }
    }
}

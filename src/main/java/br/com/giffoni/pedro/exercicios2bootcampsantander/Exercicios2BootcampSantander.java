/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.com.giffoni.pedro.exercicios2bootcampsantander;

import java.util.Scanner;

/**
 *
 * @author Pedro
 */
public class Exercicios2BootcampSantander {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int opcao = 10;
        
        while (opcao != 0){
        
        System.out.println("--------------MENU--------------");
        System.out.println("Digite 1 para rodar o programa 1:");
        System.out.println("Digite 2 para rodar o programa 2:");
        System.out.println("Digite 3 para rodar o programa 3:");
        System.out.println("Digite 4 para rodar o programa 4:");
        System.out.println("Digite 0 para sair:");
        
        opcao = input.nextInt();
        
        switch (opcao) {
            case 1:
                Exercicio1 ex1 = new Exercicio1();
                ex1.executarExercicio1();
                break;
            case 2:
                Exercicio2 ex2 = new Exercicio2();
                ex2.executarExercicio2();
                break;
            case 3:
                Exercicio3 ex3 = new Exercicio3();
                ex3.executarExercicio3();
                break;
            case 4:
                Exercicio4 ex4 = new Exercicio4();
                ex4.executarExercicio4();
                break;
            case 0:
                System.out.println("Encerrando programa!");
                break;
            default:
                System.out.println("Escolha uma opção válida!");
                break;
        }
    }
        input.close();     
    }
}

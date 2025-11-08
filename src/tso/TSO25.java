package tso;

import java.util.Scanner;

public class TSO25 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO25 - Tabuada (WHILE)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número para ver a tabuada: ");
        int numero = scanner.nextInt();

        System.out.println("Tabuada de " + numero + ":");
        int i = 1;
        while (i <= 10) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        }
        
        // Abaixo o restante do código
    }
}

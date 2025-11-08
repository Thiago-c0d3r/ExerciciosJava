package tso;

import java.util.Scanner;

public class TSO12 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO12 - Tabuada de um número (FOR)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número para ver a tabuada: ");
        int numero = scanner.nextInt();

        System.out.println("Tabuada de " + numero + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
        
        // Abaixo o restante do código
    }
}

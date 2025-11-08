package tso;

import java.util.Scanner;

public class TSO27 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO27 - Quantidade de números ímpares digitados (WHILE)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        int contador = 0;
        int impares = 0;
        int numero;

        System.out.println("Digite 10 números inteiros:");
        
        while (contador < 10) {
            System.out.print("Número " + (contador + 1) + ": ");
            numero = scanner.nextInt();
            
            if (numero % 2 != 0) {
                impares++;
            }
            
            contador++;
        }

        System.out.println("Você digitou " + impares + " números ímpares.");
        
        // Abaixo o restante do código
    }
}

package tso;

import java.util.Scanner;

public class TSO37 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO37 - Soma até o número ser múltiplo de 10 (DO-WHILE)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        int soma = 0;
        int numero;

        System.out.println("Digite números para somar (digite um múltiplo de 10 para parar):");
        
        do {
            System.out.print("Número: ");
            
            // Verifica se a entrada é um inteiro
            if (scanner.hasNextInt()) {
                numero = scanner.nextInt();
                soma += numero;
            } else {
                System.out.println("Entrada inválida. Digite um número inteiro.");
                scanner.next(); // Consumir a entrada inválida
                numero = 0; // Define um número que não é múltiplo de 10 para continuar o loop
                continue;
            }

        } while (numero % 10 != 0);

        System.out.println("A soma total dos números inseridos (incluindo o múltiplo de 10) é: " + soma);
        
        // Abaixo o restante do código
    }
}

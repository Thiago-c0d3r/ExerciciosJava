package tso;

import java.util.Scanner;

public class TSO35 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO35 - Número positivo obrigatório (DO-WHILE)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Digite um número positivo: ");
            
            // Verifica se a entrada é um inteiro
            if (scanner.hasNextInt()) {
                numero = scanner.nextInt();
            } else {
                System.out.println("Entrada inválida. Digite um número inteiro.");
                scanner.next(); // Consumir a entrada inválida
                numero = 0; // Define um número inválido para continuar o loop
                continue;
            }

            if (numero <= 0) {
                System.out.println("O número deve ser maior que zero. Tente novamente.");
            }
        } while (numero <= 0);

        System.out.println("Número positivo digitado: " + numero);
        
        // Abaixo o restante do código
    }
}

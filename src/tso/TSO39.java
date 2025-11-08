package tso;

import java.util.Scanner;

public class TSO39 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO39 - Validar número entre 1 e 5 (DO-WHILE)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Digite um número entre 1 e 5: ");
            
            // Verifica se a entrada é um inteiro
            if (scanner.hasNextInt()) {
                numero = scanner.nextInt();
            } else {
                System.out.println("Entrada inválida. Digite um número inteiro.");
                scanner.next(); // Consumir a entrada inválida
                numero = 0; // Define um número fora do intervalo para continuar o loop
                continue;
            }

            if (numero < 1 || numero > 5) {
                System.out.println("Número fora do intervalo (1 a 5). Tente novamente.");
            }
        } while (numero < 1 || numero > 5);

        System.out.println("Número válido digitado: " + numero);
        
        // Abaixo o restante do código
    }
}

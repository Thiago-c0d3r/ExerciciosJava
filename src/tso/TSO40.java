package tso;

import java.util.Scanner;

public class TSO40 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO40 - Ler números e mostrar o maior (DO-WHILE)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        int numero;
        int maior = Integer.MIN_VALUE;
        boolean primeiroNumero = true;

        System.out.println("Digite números positivos (digite um número negativo para parar):");
        
        do {
            System.out.print("Número: ");
            
            // Verifica se a entrada é um inteiro
            if (scanner.hasNextInt()) {
                numero = scanner.nextInt();
            } else {
                System.out.println("Entrada inválida. Digite um número inteiro.");
                scanner.next(); // Consumir a entrada inválida
                continue;
            }

            if (numero >= 0) {
                if (primeiroNumero || numero > maior) {
                    maior = numero;
                    primeiroNumero = false;
                }
            }
        } while (numero >= 0);

        if (primeiroNumero) {
            System.out.println("Nenhum número positivo foi digitado.");
        } else {
            System.out.println("O maior número positivo digitado foi: " + maior);
        }
        
        // Abaixo o restante do código
    }
}

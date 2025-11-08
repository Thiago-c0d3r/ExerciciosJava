package tso;

import java.util.Scanner;

public class TSO24 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO24 - Verificar se um número é positivo (WHILE)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        int numero;

        System.out.println("Digite um número positivo para continuar.");
        
        do {
            System.out.print("Digite um número: ");
            numero = scanner.nextInt();
            
            if (numero <= 0) {
                System.out.println("Número não é positivo. Tente novamente.");
            }
        } while (numero <= 0);

        System.out.println("Número positivo digitado: " + numero);
        
        // Abaixo o restante do código
    }
}

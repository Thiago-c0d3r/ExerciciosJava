package tso;

import java.util.Scanner;

public class TSO34 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO34 - Pedir senha até acertar (DO-WHILE)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        int senhaCorreta = 1111;
        int senhaDigitada;

        do {
            System.out.print("Digite a senha (1111 para acesso): ");
            
            // Verifica se a entrada é um inteiro
            if (scanner.hasNextInt()) {
                senhaDigitada = scanner.nextInt();
            } else {
                System.out.println("Entrada inválida. Digite apenas números.");
                scanner.next(); // Consumir a entrada inválida
                senhaDigitada = 0; // Define uma senha inválida para continuar o loop
                continue;
            }

            if (senhaDigitada != senhaCorreta) {
                System.out.println("Senha incorreta. Tente novamente.");
            }
        } while (senhaDigitada != senhaCorreta);

        System.out.println("Acesso liberado!");
        
        // Abaixo o restante do código
    }
}

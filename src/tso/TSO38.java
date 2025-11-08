package tso;

import java.util.Scanner;

public class TSO38 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO38 - Confirmar saída com 's' (DO-WHILE)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        String opcao;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Continuar no programa");
            System.out.println("S - Sair do programa");
            System.out.print("Deseja sair? (S/N): ");
            opcao = scanner.nextLine();

            if (opcao.equalsIgnoreCase("1") || opcao.equalsIgnoreCase("n")) {
                System.out.println("Continuando no programa...");
            } else if (!opcao.equalsIgnoreCase("s")) {
                System.out.println("Opção inválida. Tente novamente.");
            }
        } while (!opcao.equalsIgnoreCase("s"));

        System.out.println("Programa encerrado. Obrigado!");
        
        // Abaixo o restante do código
    }
}

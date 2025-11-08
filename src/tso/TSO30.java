package tso;

import java.util.Scanner;

public class TSO30 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO30 - Menu até escolher sair (WHILE)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        String opcao = "";

        while (!opcao.equalsIgnoreCase("sair")) {
            System.out.println("\n--- MENU ---");
            System.out.println("Digite 'continuar' para prosseguir.");
            System.out.println("Digite 'sair' para encerrar.");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextLine();

            if (opcao.equalsIgnoreCase("continuar")) {
                System.out.println("Continuando...");
            } else if (!opcao.equalsIgnoreCase("sair")) {
                System.out.println("Opção inválida. Tente novamente.");
            }
        }

        System.out.println("Programa encerrado. Obrigado!");
        
        // Abaixo o restante do código
    }
}

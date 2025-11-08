package tso;

import java.util.Scanner;

public class TSO33 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO33 - Menu com opção de sair (DO-WHILE)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            
            // Verifica se a entrada é um inteiro
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Consumir a nova linha
            } else {
                System.out.println("Entrada inválida. Digite 1 ou 2.");
                scanner.nextLine(); // Consumir a entrada inválida
                opcao = 0; // Define uma opção inválida para continuar o loop
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.println("Você escolheu a mensagem!");
                    break;
                case 2:
                    System.out.println("Saindo do programa...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 2);
        
        // Abaixo o restante do código
    }
}

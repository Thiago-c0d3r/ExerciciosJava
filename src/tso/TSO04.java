package tso;

import java.util.Scanner;

public class TSO04 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO04 - Pode votar?");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();

        if (idade < 16) {
            System.out.println("Você não pode votar.");
        } else if (idade >= 18 && idade <= 70) {
            System.out.println("Seu voto é obrigatório.");
        } else {
            System.out.println("Seu voto é facultativo.");
        }
        
        // Abaixo o restante do código
    }
}

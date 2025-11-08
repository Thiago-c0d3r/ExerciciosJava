package tso;

import java.util.Scanner;

public class TSO22 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO22 - Soma de números até digitar zero (WHILE)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        int soma = 0;
        int numero;

        System.out.println("Digite números para somar (digite 0 para parar):");
        
        // O loop while deve garantir que a condição seja verificada antes da primeira iteração
        // Para isso, precisamos ler o primeiro número antes do loop ou usar um do-while
        // Como a instrução é usar WHILE, faremos a leitura inicial.
        System.out.print("Número: ");
        numero = scanner.nextInt();

        while (numero != 0) {
            soma += numero;
            System.out.print("Número: ");
            numero = scanner.nextInt();
        }

        System.out.println("A soma total é: " + soma);
        
        // Abaixo o restante do código
    }
}

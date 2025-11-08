package tso;

import java.util.Scanner;

public class TSO20 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO20 - Números de Fibonacci (FOR)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a quantidade de termos de Fibonacci que deseja: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("A quantidade de termos deve ser positiva.");
        } else {
            long a = 0;
            long b = 1;
            long proximo;

            System.out.print("Sequência de Fibonacci com " + n + " termos: ");

            for (int i = 1; i <= n; i++) {
                System.out.print(a + (i < n ? ", " : ""));
                proximo = a + b;
                a = b;
                b = proximo;
            }
            System.out.println();
        }
        
        // Abaixo o restante do código
    }
}

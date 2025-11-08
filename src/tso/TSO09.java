package tso;

import java.util.Scanner;
import java.util.Arrays;

public class TSO09 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO09 - Ordem crescente (três números)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[3];

        System.out.print("Digite o primeiro número: ");
        numeros[0] = scanner.nextInt();
        System.out.print("Digite o segundo número: ");
        numeros[1] = scanner.nextInt();
        System.out.print("Digite o terceiro número: ");
        numeros[2] = scanner.nextInt();

        // Ordena o array
        Arrays.sort(numeros);

        System.out.print("Números em ordem crescente: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + (i < numeros.length - 1 ? ", " : ""));
        }
        System.out.println();
        
        // Abaixo o restante do código
    }
}

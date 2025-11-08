package tso;

import java.util.Scanner;

public class TSO29 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO29 - Contar dígitos de um número (WHILE)");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número inteiro positivo: ");
        int numero = scanner.nextInt();
        
        if (numero < 0) {
            System.out.println("O número deve ser positivo.");
        } else if (numero == 0) {
            System.out.println("O número 0 tem 1 dígito.");
        } else {
            int contadorDigitos = 0;
            int tempNumero = numero;
            
            while (tempNumero > 0) {
                tempNumero /= 10;
                contadorDigitos++;
            }
            
            System.out.println("O número " + numero + " tem " + contadorDigitos + " dígitos.");
        }
        
        // Abaixo o restante do código
    }
}

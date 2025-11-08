package tso;

import java.util.Scanner;

public class TSO07 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO07 - Triângulo válido");
        System.out.println("**************************************************");
        // **************************************************

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o comprimento do lado A: ");
        double a = scanner.nextDouble();
        System.out.print("Digite o comprimento do lado B: ");
        double b = scanner.nextDouble();
        System.out.print("Digite o comprimento do lado C: ");
        double c = scanner.nextDouble();

        // Condição de existência de um triângulo: a soma de dois lados deve ser maior que o terceiro.
        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("Os lados formam um triângulo válido.");
            
            // Classificação do triângulo
            if (a == b && b == c) {
                System.out.println("É um triângulo Equilátero.");
            } else if (a == b || a == c || b == c) {
                System.out.println("É um triângulo Isósceles.");
            } else {
                System.out.println("É um triângulo Escaleno.");
            }
        } else {
            System.out.println("Os lados NÃO formam um triângulo válido.");
        }
        
        // Abaixo o restante do código
    }
}

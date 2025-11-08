package tso;

public class TSO28 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO28 - Soma dos pares entre 1 e 100 (WHILE)");
        System.out.println("**************************************************");
        // **************************************************

        int soma = 0;
        int i = 2; // Começa no primeiro número par
        
        while (i <= 100) {
            soma += i;
            i += 2; // Pula para o próximo número par
        }

        System.out.println("A soma de todos os números pares entre 1 e 100 é: " + soma);
        
        // Abaixo o restante do código
    }
}

package tso;

public class TSO18 {
    public static void main(String[] args) {
        // **************************************************
        System.out.println("**************************************************");
        System.out.println("ALUNO: Thiago de Sousa Oliveira - RA: 0025316");
        System.out.println("CLASSE: TSO18 - Múltiplos de 3 entre 1 e 30 (FOR)");
        System.out.println("**************************************************");
        // **************************************************

        System.out.println("Múltiplos de 3 entre 1 e 30:");
        for (int i = 1; i <= 30; i++) {
            if (i % 3 == 0) {
                System.out.print(i + (i < 30 ? ", " : ""));
            }
        }
        System.out.println();
        
        // Abaixo o restante do código
    }
}

import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int aprovados = 0, exame = 0, reprovados = 0;
        double somaClasse = 0;

        for (int i = 1; i <= 6; i++) {
            System.out.println("Aluno " + i);

            double n1 = sc.nextDouble();
            double n2 = sc.nextDouble();

            double media = (n1 + n2) / 2;
            somaClasse += media;

            if (media <= 3) {
                System.out.println("REPROVADO");
                reprovados++;
            } else if (media < 7) {
                System.out.println("EXAME");
                exame++;
            } else {
                System.out.println("APROVADO");
                aprovados++;
            }
        }

        System.out.println("Aprovados: " + aprovados);
        System.out.println("Exame: " + exame);
        System.out.println("Reprovados: " + reprovados);
        System.out.println("Média da classe: " + (somaClasse / 6));

        sc.close();
    }
}
import java.util.Scanner;

public class ex7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int countMais50 = 0;
        double somaAltura = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("Pessoa " + i);
            System.out.print("Idade: ");
            int idade = sc.nextInt();
            System.out.print("Altura: ");
            double altura = sc.nextDouble();

            if (idade > 50) {
                somaAltura += altura;
                countMais50++;
            }
        }

        if (countMais50 > 0) {
            double media = somaAltura / countMais50;
            System.out.println("Média das alturas das pessoas com mais de 50 anos: " + media);
        } else {
            System.out.println("Não há pessoas com mais de 50 anos.");
        }

        sc.close();
    }
}
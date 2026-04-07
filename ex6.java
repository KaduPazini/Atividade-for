import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int mais50 = 0;
        int count1020 = 0;
        double somaAltura1020 = 0;
        int abaixo40 = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("Pessoa " + i);

            int idade = sc.nextInt();
            double altura = sc.nextDouble();
            double peso = sc.nextDouble();

            if (idade > 50) {
                mais50++;
            }

            if (idade >= 10 && idade <= 20) {
                somaAltura1020 += altura;
                count1020++;
            }

            if (peso < 40) {
                abaixo40++;
            }
        }

        System.out.println("Maiores de 50: " + mais50);

        if (count1020 > 0) {
            System.out.println("Média altura (10-20): " + (somaAltura1020 / count1020));
        } else {
            System.out.println("Sem pessoas entre 10 e 20 anos");
        }

        System.out.println("Porcentagem abaixo 40kg: " + (abaixo40 * 100.0 / 10) + "%");

        sc.close();
    }
}
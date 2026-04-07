import java.util.Scanner;

public class ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int voto;
        int c1 = 0, c2 = 0, c3 = 0, c4 = 0;
        int nulos = 0, brancos = 0;
        int total = 10;

        for (int i = 1; i <= total; i++) {
            System.out.print("Digite o voto: ");
            voto = sc.nextInt();

            switch (voto) {
                case 1: c1++; break;
                case 2: c2++; break;
                case 3: c3++; break;
                case 4: c4++; break;
                case 5: nulos++; break;
                case 6: brancos++; break;
                default:
                    System.out.println("Voto inválido!");
                    i--;
            }
        }

        System.out.println("C1: " + c1);
        System.out.println("C2: " + c2);
        System.out.println("C3: " + c3);
        System.out.println("C4: " + c4);
        System.out.println("Nulos: " + nulos);
        System.out.println("Brancos: " + brancos);

        double percNulos = (nulos * 100.0) / total;
        double percBrancos = (brancos * 100.0) / total;

        System.out.println("Percentual nulos: " + percNulos + "%");
        System.out.println("Percentual brancos: " + percBrancos + "%");

        sc.close();
    }
}
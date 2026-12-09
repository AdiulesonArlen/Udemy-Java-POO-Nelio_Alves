import java.util.Locale;
import java.util.Scanner;

public class Exercicio05 {
    /*
    Fazer um programa para ler o código de uma peça 1, o número de peças 1, o valor unitário de cada peça 1, o código de uma peça 2, o número de peças 2 e o valor unitário de cada peça 2. Calcule e mostre o valor a ser pago.
     */
    public static void main() {
        // 1. Locale sempre antes do Scanner
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        // 2. Leitura direta sem nextLine() no meio
        int codPeca1 = sc.nextInt();
        int qtdPecas1 = sc.nextInt();
        double valorPeca1 = sc.nextDouble();
        double totalPeca1 = valorPeca1 * qtdPecas1;

        int codPeca2 = sc.nextInt();
        int qtdPecas2 = sc.nextInt();
        double valorPeca2 = sc.nextDouble();
        double totalPeca2 = valorPeca2 * qtdPecas2;

        // 3. Saída formatada com R$ e 2 casas decimais
        double totalGeral = totalPeca1 + totalPeca2;
        System.out.printf("VALOR A PAGAR: R$ %.2f%n", totalGeral);

        sc.close();
    }
}

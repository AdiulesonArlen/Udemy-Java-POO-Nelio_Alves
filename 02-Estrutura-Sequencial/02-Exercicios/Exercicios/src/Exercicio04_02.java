import java.util.Locale;
import java.util.Scanner;

public class Exercicio04_02 {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int numFuncionario = sc.nextInt();
        sc.nextLine();
        double horasTrabalhadas = sc.nextDouble();
        double salario = sc.nextDouble();
        double horasSalario = salario / horasTrabalhadas;


        System.out.println("NUMBER = " + numFuncionario);
        System.out.printf("SASALRY = U$ %.2f%n", horasSalario);

        sc.close();
    }
}

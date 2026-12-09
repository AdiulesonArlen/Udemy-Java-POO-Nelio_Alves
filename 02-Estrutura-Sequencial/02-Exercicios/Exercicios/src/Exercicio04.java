import java.util.Locale;
import java.util.Scanner;

public class Exercicio04 {
    /*
    Fazer um programa que leia o número de um funcionário, seu número de horas trabalhadas, o valor que recebe por hora e calcula o salário desse funcionário. A seguir, mostre o número e o salário do funcionário, com duas casas decimais.
     */
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int numFuncionario = sc.nextInt();
        sc.nextLine();
        double horasTrabalhadas = sc.nextDouble();
        double horasSalario = sc.nextDouble();

        double salario = horasTrabalhadas * horasSalario;

        System.out.println("NUMBER = " + numFuncionario);
        System.out.printf("SASALRY = U$ %.2f%n", salario);

        sc.close();
    }
}

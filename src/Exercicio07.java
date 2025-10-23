import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        double n1 = leitor.nextDouble();
        System.out.print("Digite a segunda nota: ");
        double n2 = leitor.nextDouble();
        System.out.print("Digite a terceira nota: ");
        double n3 = leitor.nextDouble();

        System.out.println("Média: " + media(n1, n2, n3));
    }

    public static double media(double a, double b, double c) {
        return (a + b + c) / 3;
    }
}

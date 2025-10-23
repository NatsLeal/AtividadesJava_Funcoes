import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite a base: ");
        double base = leitor.nextDouble();
        System.out.print("Digite o expoente: ");
        double exp = leitor.nextDouble();

        System.out.println("Resultado: " + potencia(base, exp));
    }

    public static double potencia(double base, double exp) {
        return Math.pow(base, exp);
    }
}


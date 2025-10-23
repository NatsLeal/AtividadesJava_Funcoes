import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número: ");
        double n = leitor.nextDouble();

        System.out.println("Raiz quadrada: " + raizQuadrada(n));
    }

    public static double raizQuadrada(double n) {
        return Math.sqrt(n);
    }
}

import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int a = leitor.nextInt();
        System.out.print("Digite o segundo número: ");
        int b = leitor.nextInt();

        System.out.println("Maior número: " + maior(a, b));
    }

    public static int maior(int a, int b) {
        return (a > b) ? a : b;
    }
}


import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = leitor.nextInt();

        System.out.println("É par? " + ehPar(num));
    }

    public static boolean ehPar(int n) {
        return n % 2 == 0;
    }
}


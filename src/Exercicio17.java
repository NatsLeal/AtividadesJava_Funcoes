import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = leitor.nextInt();

        imprimirDeUmAN(n);
    }

    public static void imprimirDeUmAN(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }
    }
}


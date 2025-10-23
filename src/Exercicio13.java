import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número N: ");
        int n = leitor.nextInt();

        System.out.println("Quantidade de pares até " + n + ": " + contarPares(n));
    }

    public static int contarPares(int n) {
        int contador = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) contador++;
        }
        return contador;
    }
}


import java.util.Scanner;

public class Exercicio20 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int a = leitor.nextInt();
        System.out.print("Digite o segundo número: ");
        int b = leitor.nextInt();
        System.out.print("Digite o terceiro número: ");
        int c = leitor.nextInt();

        System.out.println("Menor número: " + menorDeTres(a, b, c));
    }

    public static int menorDeTres(int a, int b, int c) {
        int menor = a;
        if (b < menor) menor = b;
        if (c < menor) menor = c;
        return menor;
    }
}


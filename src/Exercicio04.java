import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = leitor.nextInt();

        System.out.println("Dobro: " + dobro(num));
    }

    public static int dobro(int n) {
        return n * 2;
    }
}

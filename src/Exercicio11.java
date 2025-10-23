import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        int idade = leitor.nextInt();

        System.out.println("Maior de idade? " + maiorDeIdade(idade));
    }

    public static boolean maiorDeIdade(int idade) {
        return idade >= 18;
    }
}


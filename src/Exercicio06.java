import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite seu nome: ");
        String nome = leitor.nextLine();

        saudacao(nome);
    }

    public static void saudacao(String nome) {
        System.out.println("Olá, " + nome + "!");
    }
}

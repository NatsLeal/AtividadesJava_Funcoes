import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite seu peso (kg): ");
        double peso = leitor.nextDouble();
        System.out.print("Digite sua altura (m): ");
        double altura = leitor.nextDouble();

        System.out.println("Seu IMC é: " + calcularIMC(peso, altura));
    }

    public static double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }
}

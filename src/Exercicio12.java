import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite a temperatura em Celsius: ");
        double c = leitor.nextDouble();

        System.out.println("Em Fahrenheit: " + celsiusParaFahrenheit(c));
    }

    public static double celsiusParaFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }
}


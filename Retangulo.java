import java.util.Scanner;

public class Retangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe a base do retângulo: ");
        double base = lerNumero(scanner);

        System.out.print("Informe a altura do retângulo: ");
        double altura = lerNumero(scanner);

        double area = base * altura;
        System.out.printf("Área do retângulo: %.2f%n", area);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

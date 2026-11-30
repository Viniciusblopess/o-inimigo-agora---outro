import java.util.Scanner;

public class Triangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe a base do triângulo: ");
        double base = lerNumero(scanner);

        System.out.print("Informe a altura do triângulo: ");
        double altura = lerNumero(scanner);

        double area = (base * altura) / 2;
        System.out.printf("Área do triângulo: %.2f%n", area);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

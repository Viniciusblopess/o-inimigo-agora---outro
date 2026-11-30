import java.util.Scanner;

public class Circulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o raio do círculo: ");
        double raio = lerNumero(scanner);

        double area = Math.PI * raio * raio;
        System.out.printf("Área do círculo: %.2f%n", area);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

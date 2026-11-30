import java.util.Scanner;

public class Quadrado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o lado do quadrado: ");
        double lado = lerNumero(scanner);

        double area = lado * lado;
        System.out.printf("Área do quadrado: %.2f%n", area);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

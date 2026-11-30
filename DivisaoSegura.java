import java.util.Scanner;

public class DivisaoSegura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o primeiro valor: ");
        double dividendo = lerNumero(scanner);

        double divisor;
        do {
            System.out.print("Informe o segundo valor (maior que zero): ");
            divisor = lerNumero(scanner);
            if (divisor <= 0) {
                System.out.println("O segundo valor deve ser positivo. Tente novamente.");
            }
        } while (divisor <= 0);

        System.out.printf("Resultado da divisão: %.2f%n", dividendo / divisor);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

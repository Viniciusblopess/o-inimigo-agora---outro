import java.util.Scanner;

public class Trapezio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe a base maior do trapézio: ");
        double baseMaior = lerNumero(scanner);

        System.out.print("Informe a base menor do trapézio: ");
        double baseMenor = lerNumero(scanner);

        System.out.print("Informe a altura do trapézio: ");
        double altura = lerNumero(scanner);

        double area = ((baseMaior + baseMenor) * altura) / 2;
        System.out.printf("Área do trapézio: %.2f%n", area);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

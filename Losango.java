import java.util.Scanner;

public class Losango {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe a diagonal maior do losango: ");
        double diagonalMaior = lerNumero(scanner);

        System.out.print("Informe a diagonal menor do losango: ");
        double diagonalMenor = lerNumero(scanner);

        double area = (diagonalMaior * diagonalMenor) / 2;
        System.out.printf("Área do losango: %.2f%n", area);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

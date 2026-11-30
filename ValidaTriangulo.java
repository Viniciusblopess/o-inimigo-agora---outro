import java.util.Scanner;

public class ValidaTriangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o lado A: ");
        double a = lerNumero(scanner);
        System.out.print("Informe o lado B: ");
        double b = lerNumero(scanner);
        System.out.print("Informe o lado C: ");
        double c = lerNumero(scanner);

        boolean formaTriangulo = a > 0 && b > 0 && c > 0
                && a < b + c && b < a + c && c < a + b;

        if (formaTriangulo) {
            System.out.println("Os valores formam um triângulo.");
        } else {
            System.out.println("Os valores não formam um triângulo.");
        }
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

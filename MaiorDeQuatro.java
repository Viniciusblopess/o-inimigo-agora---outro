import java.util.Scanner;

public class MaiorDeQuatro {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double maior = Double.NEGATIVE_INFINITY;

        for (int i = 1; i <= 4; i++) {
            System.out.print("Informe o " + i + "º valor: ");
            double valor = lerNumero(scanner);
            if (valor > maior) {
                maior = valor;
            }
        }

        System.out.println("O maior valor é: " + maior);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

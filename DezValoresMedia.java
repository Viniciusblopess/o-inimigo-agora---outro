import java.util.Scanner;

public class DezValoresMedia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] valores = new double[10];
        double soma = 0;

        for (int i = 0; i < valores.length; i++) {
            System.out.print("Informe o " + (i + 1) + "º valor: ");
            valores[i] = lerNumero(scanner);
            soma += valores[i];
        }

        System.out.println("Valores informados:");
        for (double valor : valores) {
            System.out.println(valor);
        }
        System.out.printf("Média aritmética: %.2f%n", soma / valores.length);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

import java.util.Arrays;
import java.util.Scanner;

public class SomaDosDoisMaioresDeCinco {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] valores = new double[5];

        for (int i = 0; i < valores.length; i++) {
            System.out.print("Informe o " + (i + 1) + "º valor: ");
            valores[i] = lerNumero(scanner);
        }

        Arrays.sort(valores);
        double soma = valores[3] + valores[4];
        System.out.println("A soma dos dois maiores valores é: " + soma);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

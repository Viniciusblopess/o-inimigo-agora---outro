import java.util.Arrays;
import java.util.Scanner;

public class SomaDosDoisMaioresDeTres {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] valores = new double[3];

        for (int i = 0; i < valores.length; i++) {
            System.out.print("Informe o " + (i + 1) + "º valor: ");
            valores[i] = lerNumero(scanner);
        }

        Arrays.sort(valores);
        double soma = valores[1] + valores[2];
        System.out.println("A soma dos dois maiores valores é: " + soma);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

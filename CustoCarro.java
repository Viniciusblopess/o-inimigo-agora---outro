import java.util.Scanner;

public class CustoCarro {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o custo de fábrica do carro (R$): ");
        double custoFabrica = lerNumero(scanner);

        double percentualDistribuidor = custoFabrica * 0.28;
        double impostos = custoFabrica * 0.45;
        double custoFinal = custoFabrica + percentualDistribuidor + impostos;

        System.out.printf("Custo de fábrica: R$ %.2f%n", custoFabrica);
        System.out.printf("Percentual do distribuidor (28%%): R$ %.2f%n", percentualDistribuidor);
        System.out.printf("Impostos (45%%): R$ %.2f%n", impostos);
        System.out.printf("Custo final ao consumidor: R$ %.2f%n", custoFinal);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

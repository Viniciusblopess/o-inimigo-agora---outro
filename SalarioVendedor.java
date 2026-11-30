import java.util.Scanner;

public class SalarioVendedor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe a quantidade de carros vendidos: ");
        int carrosVendidos = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Informe o valor total das vendas (R$): ");
        double totalVendas = lerNumero(scanner);
        System.out.print("Informe o salário fixo mensal (R$; o valor inicial informado é 5000): ");
        double salarioFixo = lerNumero(scanner);
        System.out.print("Informe a comissão fixa por carro vendido (R$): ");
        double comissaoPorCarro = lerNumero(scanner);

        double comissaoCarros = carrosVendidos * comissaoPorCarro;
        double percentualVendas = totalVendas * 0.05;
        double salarioFinal = salarioFixo + comissaoCarros + percentualVendas;

        System.out.println("Carros vendidos: " + carrosVendidos);
        System.out.printf("Total das vendas: R$ %.2f%n", totalVendas);
        System.out.printf("Salário fixo: R$ %.2f%n", salarioFixo);
        System.out.printf("Comissão por carros: %d x R$ %.2f = R$ %.2f%n",
                carrosVendidos, comissaoPorCarro, comissaoCarros);
        System.out.printf("Comissão de 5%% sobre as vendas: R$ %.2f%n", percentualVendas);
        System.out.printf("Salário final: R$ %.2f%n", salarioFinal);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

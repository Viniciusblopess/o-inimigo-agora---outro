import java.util.Scanner;

public class NotaFiscal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o nome do produto: ");
        String produto = scanner.nextLine().trim();
        System.out.print("Informe a quantidade adquirida: ");
        int quantidade = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Informe o preço unitário (R$): ");
        double precoUnitario = lerNumero(scanner);

        double valorVenda = quantidade * precoUnitario;
        double percentualDesconto;
        if (quantidade <= 5) {
            percentualDesconto = 2;
        } else if (quantidade <= 10) {
            percentualDesconto = 3;
        } else {
            percentualDesconto = 5;
        }

        double valorDesconto = valorVenda * percentualDesconto / 100;
        double imposto = valorVenda * 0.20;
        double totalPagar = valorVenda - valorDesconto;

        System.out.println("\n========== NOTA FISCAL ==========");
        System.out.println("Produto: " + produto);
        System.out.println("Quantidade: " + quantidade);
        System.out.printf("Preço unitário: R$ %.2f%n", precoUnitario);
        System.out.printf("Valor da venda: R$ %.2f%n", valorVenda);
        System.out.printf("Desconto (%.0f%%): R$ %.2f%n", percentualDesconto, valorDesconto);
        System.out.printf("Imposto calculado (20%%): R$ %.2f%n", imposto);
        System.out.printf("Total a pagar (venda menos desconto): R$ %.2f%n", totalPagar);
        System.out.println("=================================");
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

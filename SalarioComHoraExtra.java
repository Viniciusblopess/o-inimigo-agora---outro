import java.util.Scanner;

public class SalarioComHoraExtra {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe as horas trabalhadas no mês: ");
        double horasTrabalhadas = lerNumero(scanner);
        System.out.print("Informe o salário por hora (R$): ");
        double salarioPorHora = lerNumero(scanner);

        double horasRegulares = Math.min(horasTrabalhadas, 160);
        double horasExtras = Math.max(horasTrabalhadas - 160, 0);
        double pagamentoRegular = horasRegulares * salarioPorHora;
        double pagamentoExtra = horasExtras * salarioPorHora * 1.5;
        double salarioTotal = pagamentoRegular + pagamentoExtra;

        System.out.printf("Horas regulares: %.2f (R$ %.2f)%n", horasRegulares, pagamentoRegular);
        System.out.printf("Horas extras: %.2f (R$ %.2f)%n", horasExtras, pagamentoExtra);
        System.out.printf("Salário total: R$ %.2f%n", salarioTotal);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

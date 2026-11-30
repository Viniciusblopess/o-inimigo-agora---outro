import java.util.Scanner;

public class MaiorDeTres {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o primeiro valor: ");
        double primeiro = lerNumero(scanner);
        System.out.print("Informe o segundo valor: ");
        double segundo = lerNumero(scanner);
        System.out.print("Informe o terceiro valor: ");
        double terceiro = lerNumero(scanner);

        double maior = Math.max(primeiro, Math.max(segundo, terceiro));
        System.out.println("O maior valor é: " + maior);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

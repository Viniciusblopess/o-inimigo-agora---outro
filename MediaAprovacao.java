import java.util.Scanner;

public class MediaAprovacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double soma = 0;

        for (int i = 1; i <= 4; i++) {
            System.out.print("Informe a nota da avaliação " + i + ": ");
            soma += lerNumero(scanner);
        }

        double media = soma / 4;
        System.out.printf("Média do semestre: %.2f%n", media);
        if (media >= 6.0) {
            System.out.println("PARABÉNS! Você foi aprovado!");
        }

        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

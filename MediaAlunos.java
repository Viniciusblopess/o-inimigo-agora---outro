import java.util.Scanner;

public class MediaAlunos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int aprovados = 0;
        String resposta;

        do {
            double soma = 0;
            for (int i = 1; i <= 6; i++) {
                System.out.print("Informe a nota " + i + " do aluno: ");
                soma += lerNumero(scanner);
            }

            double media = soma / 6;
            System.out.printf("Média final do aluno: %.2f%n", media);
            if (media >= 6.5) {
                aprovados++;
            }

            System.out.print("Calcular a média de outro aluno? Sim/Não: ");
            resposta = scanner.nextLine().trim();
        } while (resposta.equalsIgnoreCase("S"));

        System.out.println("Quantidade de alunos aprovados: " + aprovados);
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}

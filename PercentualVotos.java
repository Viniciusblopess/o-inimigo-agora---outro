import java.util.Scanner;

public class PercentualVotos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o total de eleitores: ");
        int totalEleitores = Integer.parseInt(scanner.nextLine().trim());
        if (totalEleitores <= 0) {
            System.out.println("O total de eleitores deve ser maior que zero.");
            scanner.close();
            return;
        }

        System.out.print("Informe a quantidade de votos brancos: ");
        int brancos = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Informe a quantidade de votos válidos: ");
        int validos = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Informe a quantidade de votos nulos: ");
        int nulos = Integer.parseInt(scanner.nextLine().trim());

        System.out.printf("Votos brancos: %d (%.2f%%)%n", brancos, percentual(brancos, totalEleitores));
        System.out.printf("Votos válidos: %d (%.2f%%)%n", validos, percentual(validos, totalEleitores));
        System.out.printf("Votos nulos: %d (%.2f%%)%n", nulos, percentual(nulos, totalEleitores));
        scanner.close();
    }

    private static double percentual(int votos, int totalEleitores) {
        return votos * 100.0 / totalEleitores;
    }
}

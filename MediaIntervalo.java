import java.util.Scanner;

public class MediaIntervalo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o primeiro número inteiro: ");
        int primeiro = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Informe o segundo número inteiro (maior que o primeiro): ");
        int segundo = Integer.parseInt(scanner.nextLine().trim());

        long soma = 0;
        int quantidade = 0;
        for (int numero = primeiro; numero <= segundo; numero++) {
            soma += numero;
            quantidade++;
        }

        System.out.printf("Média dos inteiros no intervalo: %.2f%n", (double) soma / quantidade);
        scanner.close();
    }
}

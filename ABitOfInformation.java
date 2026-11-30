import java.util.Scanner;

public class ABitOfInformation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Informe sua idade: ");
        int idade = Integer.parseInt(scanner.nextLine());

        System.out.println("Olá, " + nome + ", sua idade é " + idade);
        scanner.close();
    }
}

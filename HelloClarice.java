import java.util.Scanner;

public class HelloClarice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe seu nome: ");
        String nome = scanner.nextLine();

        System.out.println("Olá, " + nome);
        scanner.close();
    }
}

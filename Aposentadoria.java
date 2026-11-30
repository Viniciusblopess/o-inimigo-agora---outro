import java.time.Year;
import java.util.Scanner;

public class Aposentadoria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int anoAtual = Year.now().getValue();

        System.out.print("Informe o número do empregado: ");
        String codigo = scanner.nextLine().trim();
        System.out.print("Informe o ano de nascimento: ");
        int anoNascimento = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Informe o ano de ingresso na empresa: ");
        int anoIngresso = Integer.parseInt(scanner.nextLine().trim());

        int idade = anoAtual - anoNascimento;
        int tempoTrabalho = anoAtual - anoIngresso;
        boolean podeRequerer = idade >= 65 || tempoTrabalho >= 30
                || (idade >= 60 && tempoTrabalho >= 25);

        System.out.println("Empregado: " + codigo);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Tempo de trabalho: " + tempoTrabalho + " anos");
        System.out.println(podeRequerer ? "Requerer aposentadoria" : "Não requerer");
        scanner.close();
    }
}

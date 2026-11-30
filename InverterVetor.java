import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.StringJoiner;

public class InverterVetor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] valores = new String[12];
        List<String> numeros = new ArrayList<>();
        List<String> outros = new ArrayList<>();

        System.out.println("Informe 12 valores, um por linha (podem ser números ou texto):");
        for (int i = 0; i < valores.length; i++) {
            valores[i] = scanner.nextLine().trim();
            if (ehNumero(valores[i])) {
                numeros.add(valores[i]);
            } else {
                outros.add(valores[i]);
            }
        }

        System.out.println("Saída 1 (todos os valores invertidos): " + inverter(valores));
        System.out.println("Saída 2 (separados por tipo e invertidos): "
                + inverter(numeros) + " - " + inverter(outros));
        scanner.close();
    }

    private static boolean ehNumero(String valor) {
        try {
            return Double.isFinite(Double.parseDouble(valor.replace(',', '.')));
        } catch (NumberFormatException erro) {
            return false;
        }
    }

    private static String inverter(String[] valores) {
        StringJoiner resultado = new StringJoiner(", ");
        for (int i = valores.length - 1; i >= 0; i--) {
            resultado.add(valores[i]);
        }
        return resultado.toString();
    }

    private static String inverter(List<String> valores) {
        StringJoiner resultado = new StringJoiner(", ");
        for (int i = valores.size() - 1; i >= 0; i--) {
            resultado.add(valores.get(i));
        }
        return resultado.toString();
    }
}

public class SequenciasNumericas {
    public static void main(String[] args) {
        for (int grupo = 1; grupo <= 20; grupo++) {
            int primeiroNumero = (grupo - 1) * 10 + 1;
            System.out.print("(" + grupo + ", ");
            for (int numero = primeiroNumero; numero < primeiroNumero + 10; numero++) {
                System.out.print(numero);
                if (numero < primeiroNumero + 9) {
                    System.out.print(" ");
                }
            }
            System.out.println(")");
        }
    }
}

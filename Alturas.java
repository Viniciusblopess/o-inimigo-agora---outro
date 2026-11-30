public class Alturas {
    public static void main(String[] args) {
        int alturaAnacleto = 150;
        int alturaFelisberto = 110;
        int anos = 0;

        while (alturaFelisberto <= alturaAnacleto) {
            alturaAnacleto += 2;
            alturaFelisberto += 3;
            anos++;
        }

        System.out.println("Serão necessários " + anos + " anos para Felisberto ficar mais alto.");
    }
}

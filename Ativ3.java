public class Ativ3 {
    public static void main(String[] args) {
        int[] valores = { 2, 87, 5, 20, 52, 7, 95, 44, 64, 21 };

        int pares = 0;
        int impares = 0;

        for (int i = 0; i < valores.length; i++) {

            if (valores[i] % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        System.out.println("Pares: " + pares);
        System.out.println("Impares: " + impares);
    }
}

import java.util.Scanner;

public class Ativ1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[5];
        int soma = 0;
        int maior;

        for (int i = 0; i < 5; i++) {
            System.out.println("Digite o  " + (i + 1) + "° numero:");
            numeros[i] = scanner.nextInt();
        }

        maior = numeros[0];

        for (int i = 0; i < 5; i++) {
            soma += numeros[i];

            if (numeros[i] > maior) {
                maior = numeros[i];
            }
        }
        System.out.println("Soma total: " + soma);
        System.out.println("Maior numero: " + maior);

        scanner.close();
    }

}

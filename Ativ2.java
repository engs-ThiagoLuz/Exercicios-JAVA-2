import java.util.Scanner;

public class Ativ2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double notas[] = new double[3];
        double media = 0;
        double soma = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("Digite a nota do: " + (i + 1) + "° aluno:");
            notas[i] = scanner.nextDouble();
            soma += notas[i];
        }

        media = soma / 3;

        System.out.println("Media das notas: " + media);
        scanner.close();
    }

}

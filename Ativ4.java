import java.util.Scanner;
public class Ativ4 {
    public static void main(String[] args) {
        
        int[] numeros = {10, 20, 64, 120, 6, 80};

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um valor: ");
        int valor = scanner.nextInt();

        boolean encontrado = false;

        for(int i = 0; i < numeros.length; i++){
            if (numeros[i] == valor){
                encontrado = true;
                break;
            }
        }

        if (encontrado){
            System.out.println("Valor encontrado!");
        } else{
            System.out.println("Valor nao encontrado!");
        }

        scanner.close();
    }
}

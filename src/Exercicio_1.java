import java.util.Scanner;

public class Exercicio_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Solicitar ao usuário que digite um número
        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();

        // Exibir o número informado
        System.out.println("O número informado foi " + numero);

        scanner.close();
    }
}

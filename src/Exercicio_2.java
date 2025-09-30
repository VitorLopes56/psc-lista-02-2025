import java.util.Scanner;

public class Exercicio_2 {
    public static void main(String[] args) {
        // Criar um objeto Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);
        Integer num1, num2, soma, subtracao, multiplicacao;
        // Solicitar ao usuário que digite dois números inteiros
        System.out.print("Digite o primeiro número: ");
        num1 = scanner.nextInt();

        System.out.print("Digite o segundo número: ");
        num2 = scanner.nextInt();

        // Realizar as operações matemáticas
        soma = num1 + num2;
        subtracao = num1 - num2;
        multiplicacao = num1 * num2;

        // Imprimir os resultados
        System.out.println("A soma dos dois números é: " + soma);
        System.out.println("A subtração dos dois números é: " + subtracao);
        System.out.println("A multiplicação dos dois números é: " + multiplicacao);

        // Fechar o scanner
        scanner.close();
    }
}

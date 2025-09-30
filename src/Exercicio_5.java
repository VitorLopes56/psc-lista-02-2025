import java.util.Scanner;

public class Exercicio_5 {
    public static void main(String[] args) {
        // Criar o scanner para ler os dados
        Scanner scanner = new Scanner(System.in);
        Integer pessoasAlemanha, pessoasPortugal, pessoasItalia;
        Double precoAlemanha, precoPortugal, precoItalia, totalAlemanha, totalPortugal, totalItalia, valorTotalViagens;

        // Pedir os preços das viagens e a quantidade de pessoas
        System.out.print("Digite o preço da viagem para a Alemanha: ");
        precoAlemanha = scanner.nextDouble();

        System.out.print("Digite o preço da viagem para Portugal: ");
        precoPortugal = scanner.nextDouble();

        System.out.print("Digite o preço da viagem para a Itália: ");
        precoItalia = scanner.nextDouble();

        System.out.print("Digite a quantidade de pessoas que irão para a Alemanha: ");
        pessoasAlemanha = scanner.nextInt();

        System.out.print("Digite a quantidade de pessoas que irão para Portugal: ");
        pessoasPortugal = scanner.nextInt();

        System.out.print("Digite a quantidade de pessoas que irão para a Itália: ");
        pessoasItalia = scanner.nextInt();

        // Calcular o total arrecadado por cada viagem
        totalAlemanha = precoAlemanha * pessoasAlemanha;
        totalPortugal = precoPortugal * pessoasPortugal;
        totalItalia = precoItalia * pessoasItalia;

        // Calcular o valor total de todas as viagens
        valorTotalViagens = totalAlemanha + totalPortugal + totalItalia;

        // Exibir o valor total das viagens
        System.out.println("O valor total das viagens é: R$ " + valorTotalViagens);

        // Fechar o scanner
        scanner.close();
    }
}

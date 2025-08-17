import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int quantidadeCDs;
        double valor, soma = 0;

        System.out.print("Digite a quantidade de CDs: ");
        quantidadeCDs = scanner.nextInt();

        for (int i = 1; i <= quantidadeCDs; i++) {
            System.out.print("Digite o valor do CD " + i + ": ");
            valor = scanner.nextDouble();
            soma += valor;
        }

        double media = soma / quantidadeCDs;

        System.out.println("Valor total investido: " + soma);
        System.out.println("Valor médio por CD: " + media);
    }
}

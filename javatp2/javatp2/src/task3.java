import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um valor em real:");
        double real = scanner.nextDouble();
        double dolar = real / 5.38;
        double euro = real / 6.37;
        double libra = real / 7.42;
        System.out.println("Escolha uma opção: \n1 - Dólar \n2 - Euro \n3 - Libra");
        int opcao = scanner.nextInt();
        if (opcao == 1) {
            System.out.println("O valor em dólar é: $" + String.format("%.2f", dolar));
        } else if (opcao == 2) {
            System.out.println("O valor em euro é: €" + String.format("%.2f", euro));
        } else if (opcao == 3) {
            System.out.println("O valor em libra é: £" + String.format("%.2f", libra));
        } else {
            System.out.println("Opção inválida");
        }

        scanner.close();
    }
}



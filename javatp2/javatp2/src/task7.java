import java.util.Scanner;

public class task7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Solicita o salário bruto anual ao usuário
        System.out.print("Digite seu salário bruto anual: ");
        double salarioBruto = scanner.nextDouble();
        
        double imposto = salarioBruto * 0.15; // Alíquota fixa de 15%
        double salarioLiquido = salarioBruto - imposto;
        
        // Exibe os resultados
        System.out.printf("Imposto a pagar: R$ %.2f\n", imposto);
        System.out.printf("Salário líquido: R$ %.2f\n", salarioLiquido);
        
        scanner.close();
    }
}
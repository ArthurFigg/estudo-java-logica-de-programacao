import java.util.Scanner;




public class task5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor da compra:");
        double valor = scanner.nextDouble();
        double desconto = 0;
        if (valor > 1000) {
            desconto = valor * 0.1;
        } else if (valor > 500) {
            desconto = valor * 0.05;
        }
        System.out.println("o valor foi" + valor + "O desconto aplicado foi de R$ " + desconto + "O valor final é de R$ " + (valor - desconto));
        scanner.close();

        
    }
    
}

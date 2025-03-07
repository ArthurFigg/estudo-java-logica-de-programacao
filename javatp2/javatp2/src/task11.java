import java.util.Scanner;


public class task11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite um valor inicial");
        int valorInicial = scanner.nextInt();
        System.out.println("digite um incremento");
        int incremento = scanner.nextInt();
        while (valorInicial <= 100) {
            System.out.println(valorInicial);
            valorInicial += incremento;
            
        }
        
        scanner.close();
    }
    
}

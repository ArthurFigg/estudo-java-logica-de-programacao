import java.util.Scanner;

public class task8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
       
            System.out.println("Digite os três lados do triângulo");
            double lado1 = scanner.nextDouble();
            double lado2 = scanner.nextDouble();
            double lado3 = scanner.nextDouble();
            
            if ((lado1 + lado2 > lado3) && (lado1 + lado3 > lado2) && (lado2 + lado3 > lado1)) {
                if (lado1 == lado2 && lado2 == lado3) {
                    System.out.println("O triângulo é: Equilátero");
                } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
                    System.out.println("O triângulo é: Isósceles");
                } else {
                    System.out.println("O triângulo é: Escaleno");
                }
            } else {
                System.out.println("As medidas informadas não formam um triângulo válido.");
            }
        
        
        scanner.close();
    }
}

import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);   
        System.out.println("digite sua primeira nota: ");
        double nota1 = scanner.nextDouble();
        System.out.println("digite sua segunda nota: ");
        double nota2 = scanner.nextDouble();
        System.out.println("digite sua terceira nota: ");
        double nota3 = scanner.nextDouble();
        System.out.println("digite sua quarta nota: ");
        double nota4 = scanner.nextDouble();
        double media = (nota1 + nota2 + nota3 + nota4) / 4;
        System.out.println("Sua média é: " + media);
        if (media >= 7){
            System.out.println("Aprovado");
        } else if (media >= 5 && media < 6.9){
            System.out.println("Recuperação");
        } else {
            System.out.println("Reprovado");
            
        }
    }
}
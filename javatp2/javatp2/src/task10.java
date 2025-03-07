import java.util.Scanner;
import java.util.Random;

public class task10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int numeroAleatorio = random.nextInt(100);
       ;
        while (true) {
            System.out.println("Digite um número entre 0 e 100:");
            int numero = scanner.nextInt();
            if (numero == numeroAleatorio) {
                System.out.println("Parabéns! Você acertou o número " );
                break;
            } else if (numero < numeroAleatorio) {
                System.out.println("O número é maior.");
            } else {
                System.out.println("O número é menor.");
            }
        }



        scanner.close();
    }
    
}
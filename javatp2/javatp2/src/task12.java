import java.util.Scanner;

public class task12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma palavra para eu contar quantas letras tem:");
        String palavra = scanner.nextLine();
        
       
        String[] letras = palavra.split(""); 
        
        
        int contador = letras.length;
        
        System.out.println("A palavra" + palavra +  "tem" + contador + " letras.");
        
        scanner.close();
    }
}

import java.util.Scanner;

///ate digitar  a senha que tinha digitado anteriormente a senha nao sera aceita
public class task9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite a sua senha");
        String senha = scanner.nextLine();
        while (true) {
            System.out.println("digite a senha novamente");
            String senhaDigitada = scanner.nextLine();
            if (senha.equals(senhaDigitada)) {
                System.out.println("Senha correta");
                break;
            } else {
                System.out.println("Senha incorreta, tente novamente");
            }
        }

       
        scanner.close();
    }
    
}

import java.util.Scanner;

public class task1 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hello, World!");
        System.out.println("digite seu nome: ");
        String nome = scanner.nextLine();
        System.out.println("digite sua idade: ");
        int idade = scanner.nextInt();
        System.out.println("nome do pai: ");
        String nomePai = scanner.next();
        System.out.println("nome da mãe: ");
        String nomeMae = scanner.next();
        System.out.print("Nome: " + nome + "\nIdade: " + idade + "\nNome do pai: " + nomePai + "\nNome da mãe: " + nomeMae);
         int conta1 = nome.length();
         int conta2 = nomePai.length();
         int conta3 = nomeMae.length();
        if (conta1 > conta2){
            System.out.println("O nome do pai é menor que o seu nome");
        }
        
        if (conta1 > conta3){
            System.out.println("O nome da mãe é menor que o seu nome");
        }
        scanner.close();

    }
}

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

      
        System.out.println("Digite o dia do seu nascimento:");
        int dia = scanner.nextInt();
        System.out.println("Digite o mês do seu nascimento:");
        int mes = scanner.nextInt();
        System.out.println("Digite o ano do seu nascimento:");
        int ano = scanner.nextInt();
        LocalDate dataNascimento = LocalDate.of(ano, mes, dia);
        LocalDate dataAtual = LocalDate.now();
        long idadeEmDias = ChronoUnit.DAYS.between(dataNascimento, dataAtual);
        System.out.println("Você tem aproximadamente " + idadeEmDias + " dias de vida.");
        scanner.close();
    }
}

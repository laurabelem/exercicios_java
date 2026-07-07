import java.util.Scanner;

public class IdadeUfam {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int anoAtual = scanner.nextInt();
        int anoFundacao = 1909;
        int idade = anoAtual - anoFundacao;
        
        System.out.println("A UFAM tem " + idade + " anos de fundacao");
                scanner.close();
    }
}
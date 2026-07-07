import java.util.Scanner;

public class Desconto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double preco = scanner.nextDouble();
        
        double valorFinal = preco;
        
        if (preco >= 200.00) {
            valorFinal = preco * 0.95; 
        }
        
        System.out.printf("%.2f\n", valorFinal);
        
        scanner.close();
    }
}
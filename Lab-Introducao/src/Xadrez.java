import java.util.Scanner;

public class Xadrez {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        

        int linhas = scanner.nextInt();
        
        for (int i = 0; i < linhas; i++) {
            
           
            if (i % 2 != 0) {
                System.out.print(" ");
            }
            
  
            for (int j = 0; j < linhas; j++) {
                System.out.print("* ");
            }
            
            System.out.println();
        }
        
        scanner.close();
    }
}
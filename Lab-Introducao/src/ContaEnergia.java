import java.util.Scanner;

public class ContaEnergia {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        double consumo = scan.nextDouble();
        char tipo = scan.next().charAt(0);
        
        double valorPagar = -1.00;
        
        if (consumo >= 0) {
            switch (tipo) {
                case 'R':
                    if (consumo <= 500) {
                        valorPagar = consumo * 0.40;
                    } else {
                        valorPagar = consumo * 0.65;
                    }
                    break;
                    
                case 'C':
                    if (consumo <= 1000) {
                        valorPagar = consumo * 0.55;
                    } else {
                        valorPagar = consumo * 0.60;
                    }
                    break;
                    
                case 'I':
                    if (consumo <= 5000) {
                        valorPagar = consumo * 0.55;
                    } else {
                        valorPagar = consumo * 0.60;
                    }
                    break;
            }
        }
        
        System.out.printf("%.2f\n", valorPagar);
        
        scan.close();
    }
}
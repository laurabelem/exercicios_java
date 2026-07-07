import java.util.Scanner;

public class PorcentagemAcerto {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        int[] respostas = new int[1000];
        int tamanho = 0;
        
        while (true) {
            int entrada = scan.nextInt();
            if (entrada == -1) {
                break;
            }
            respostas[tamanho] = entrada;
            tamanho++;
        }
        
        int[] gabarito = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            gabarito[i] = scan.nextInt();
        }
        
        scan.nextInt();
        
        int acertos = 0;
        for (int i = 0; i < tamanho; i++) {
            if (respostas[i] == gabarito[i]) {
                acertos++;
            }
        }
        
        double porcentagem = ((double) acertos / tamanho) * 100.0;
        System.out.printf("%.2f\n", porcentagem);
        
        scan.close();
    }
}
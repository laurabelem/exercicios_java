package br.edu.ufam.icomp.lab_excecoes;

public class RoverMain {
    public static void main(String[] args) {
        Caminho caminhoRover = new Caminho(5);

        try {
            Coordenada c1 = new Coordenada(32, 30, 2);  // (32+30)%10 = 2
            Coordenada c2 = new Coordenada(35, 40, 5);  // (35+40)%10 = 5
            Coordenada c3 = new Coordenada(38, 30, 8);  // (38+30)%10 = 8

            caminhoRover.addCoordenada(c1);
            caminhoRover.addCoordenada(c2);
            caminhoRover.addCoordenada(c3);

           
            System.out.println(caminhoRover);

        } catch (RoverException e) {
            System.out.println("Erro detectado: " + e.getMessage());
            
            caminhoRover.reset();
            System.out.println("Caminho resetado por segurança. O Rover permanecerá parado.");
        }
    }
}
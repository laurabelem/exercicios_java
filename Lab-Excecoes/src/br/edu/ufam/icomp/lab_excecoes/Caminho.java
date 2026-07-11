package br.edu.ufam.icomp.lab_excecoes;

public class Caminho {
    private Coordenada[] caminho;
    private int tamanho;

    public Caminho(int maxTam) {
        this.caminho = new Coordenada[maxTam];
        this.tamanho = 0;
    }

    public int tamanho() {
        return this.tamanho;
    }

    public void addCoordenada(Coordenada coordenada) 
            throws TamanhoMaximoExcedidoException, DistanciaEntrePontosExcedidaException {
        
        if (this.tamanho >= this.caminho.length) {
            throw new TamanhoMaximoExcedidoException();
        }

        if (this.tamanho > 0) {
            Coordenada ultimaCoordenada = this.caminho[this.tamanho - 1];
            if (ultimaCoordenada.distancia(coordenada) > 15.0) {
                throw new DistanciaEntrePontosExcedidaException();
            }
        }

        this.caminho[this.tamanho] = coordenada;
        this.tamanho++;
    }

    public void reset() {
        this.caminho = new Coordenada[this.caminho.length];
        this.tamanho = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Dados do caminho:\n");
        sb.append("  - Quantidade de pontos: ").append(this.tamanho).append("\n");
        sb.append("  - Pontos:\n");
        
        for (int i = 0; i < this.tamanho; i++) {
            sb.append("    -> ").append(this.caminho[i].toString());
            if (i < this.tamanho - 1) {
                sb.append("\n");
            }
        }
        
        return sb.toString();
    }
}
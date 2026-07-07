import java.util.ArrayList;

public class SessaoJedi {
    
    String nome;
    TreinadorJedi treinador;
    ArrayList<IniciadoJedi> iniciados;
    
    public SessaoJedi(String nome, TreinadorJedi treinador) {
        this.nome = nome;
        this.treinador = treinador;
        this.iniciados = new ArrayList<IniciadoJedi>();
    }
    
    public void addIniciado(IniciadoJedi iniciado) {
        if (getIniciado(iniciado.nome) == null) {
            iniciados.add(iniciado);
        }
    }
    
    public IniciadoJedi getIniciado(String nome) {
        for (IniciadoJedi iniciado : iniciados) {
            if (iniciado.nome.equals(nome)) {
                return iniciado;
            }
        }
        return null;
    }
    
    public double getMediaAnoNascimento() {
        if (iniciados.isEmpty()) {
            return 0.0;
        }
        double soma = 0;
        for (IniciadoJedi iniciado : iniciados) {
            soma += iniciado.anoNascimento;
        }
        return soma / iniciados.size();
    }
    
    public String getDescricao() {
        String resultado = "--> SESSÃO " + this.nome + " (Treinador: " + this.treinador.getDescricao() + ")";
        for (int i = 0; i < iniciados.size(); i++) {
            resultado += "\n  - Iniciado " + (i + 1) + ": " + iniciados.get(i).getDescricao();
        }
        return resultado;
    }
}
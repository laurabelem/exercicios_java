public class IniciadoJedi {
    
    String nome;
    String especie;
    int anoNascimento;
    
    public IniciadoJedi() {
        this(null, null, 0);
    }
    
    public IniciadoJedi(String nome, String especie, int anoNascimento) {
        this.nome = nome;
        this.especie = especie;
        this.anoNascimento = anoNascimento;
    }
    
    public String getAnoNascimento() {
        if (this.anoNascimento < 0) {
            return (-this.anoNascimento) + " ABY"; 
        } else {
            return this.anoNascimento + " DBY";
        }
    }
    
    public String getDescricao() {
        return this.nome + " (especie=" + this.especie + ", nascimento=" + this.getAnoNascimento() + ")";
    }
}
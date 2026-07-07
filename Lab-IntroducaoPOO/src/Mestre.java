public class Mestre {
    // Atributos públicos para permitir acesso e modificação direta
    public String nome;
    public int anoNascimento;
    public String afiliacao;
    public String posto;

    public Mestre() {
        this("", 0, "", ""); 
    }

    public Mestre(String nome, int anoNascimento, String afiliacao, String posto) {
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.afiliacao = afiliacao;
        this.posto = posto;
    }

    public int getIdade(int anoReferencia) {
        return anoReferencia - this.anoNascimento;
    }

    public boolean possuiForca() {
        return "Jedi".equals(this.posto) || "Sith".equals(this.posto);
    }

    public String getAnoNascimentoString() {
        if (this.anoNascimento < 0) {
            return Math.abs(this.anoNascimento) + "ABY";
        } else {
            return this.anoNascimento + "DBY";
        }
    }

    public String getDescricao() {
        return "Mestre: nome=" + this.nome + 
               ", anoNascimento=" + this.getAnoNascimentoString() + 
               ", afiliacao=" + this.afiliacao + 
               ", posto=" + this.posto + 
               ", possuiForca=" + this.possuiForca() + ".";
    }
}
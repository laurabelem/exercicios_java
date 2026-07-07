public class Conexao {
    public String tipoPorta;
    public int idProtocolo;
    public int taxaTransmissao;

    public Conexao() {
        this("", 0, 0);
    }

    public Conexao(String tipoPorta, int idProtocolo, int taxaTransmissao) {
        this.tipoPorta = tipoPorta;
        this.idProtocolo = idProtocolo;
        this.taxaTransmissao = taxaTransmissao;
    }

    public String getProtocoloString() {
        switch (this.idProtocolo) {
            case 1:
                return "Rotoscope";
            case 2:
                return "Acustico";
            case 3:
                return "Radio";
            default:
                return "Outros";
        }
    }

    public double getTaxaMBps() {
        return this.taxaTransmissao / 1024.0;
    }

    public String getDescricao() {
        return "Conexao: tipoPorta=" + this.tipoPorta + 
               ", protocolo=" + this.getProtocoloString() + 
               ", taxaTransmissao=" + this.getTaxaMBps() + "MBps.";
    }
}
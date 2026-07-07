import java.util.ArrayList;

public class Turma {
    public String nome;
    public String professor;
    public int numAlunos;
    public boolean acessivel;
    public ArrayList<Integer> horarios;

    public Turma() {
        this("", "", 0, false);
    }

    public Turma(String nome, String professor, int numAlunos, boolean acessivel) {
        this.nome = nome;
        this.professor = professor;
        this.numAlunos = numAlunos;
        this.acessivel = acessivel;
        this.horarios = new ArrayList<>(); 
    }

    public void addHorario(int horario) {
        this.horarios.add(horario);
    }

    public String getHorariosString() {
        String[] dias = {"segunda", "terça", "quarta", "quinta", "sexta"};
        String[] horas = {"8hs", "10hs", "12hs", "14hs", "16hs", "18hs", "20hs"};
        
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < horarios.size(); i++) {
            int n = horarios.get(i);
            
            int diaIdx = (n - 1) / 7;
            int horaIdx = (n - 1) % 7;
            
            sb.append(dias[diaIdx]).append(" ").append(horas[horaIdx]);
            
            if (i < horarios.size() - 1) {
                sb.append(", ");
            }
        }
        
        return sb.toString();
    }

    public String getDescricao() {
        String textoAcessivel = this.acessivel ? "sim" : "não";
        
        return "Turma: " + this.nome + "\n" +
               "Professor: " + this.professor + "\n" +
               "Número de Alunos: " + this.numAlunos + "\n" +
               "Horário: " + this.getHorariosString() + "\n" +
               "Acessível: " + textoAcessivel;
    }
}
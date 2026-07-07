import java.util.ArrayList;

public class Ensalamento {
    public ArrayList<Sala> salas;
    public ArrayList<Turma> turmas;
    public ArrayList<TurmaEmSala> ensalamento;

    public Ensalamento() {
        this.salas = new ArrayList<>();
        this.turmas = new ArrayList<>();
        this.ensalamento = new ArrayList<>();
    }

    public void addSala(Sala sala) {
        this.salas.add(sala);
    }

    public void addTurma(Turma turma) {
        this.turmas.add(turma);
    }

    public Sala getSala(Turma turma) {
        for (TurmaEmSala ts : this.ensalamento) {
            if (ts.turma == turma) {
                return ts.sala;
            }
        }
        return null;
    }

    public boolean salaDisponivel(Sala sala, int horario) {
        for (TurmaEmSala ts : this.ensalamento) {
            if (ts.sala == sala) {
                if (ts.turma.horarios.contains(horario)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean salaDisponivel(Sala sala, ArrayList<Integer> horarios) {
        for (int h : horarios) {
            if (!salaDisponivel(sala, h)) {
                return false;
            }
        }
        return true;
    }

    public boolean alocar(Turma turma, Sala sala) {
        if (turma.acessivel && !sala.acessivel) {
            return false;
        }
        if (turma.numAlunos > sala.capacidade) {
            return false;
        }
        if (!salaDisponivel(sala, turma.horarios)) {
            return false;
        }

        TurmaEmSala novaAlocacao = new TurmaEmSala(turma, sala);
        this.ensalamento.add(novaAlocacao);
        return true;
    }

    public void alocarTodas() {
        ArrayList<Turma> turmasOrdenadas = new ArrayList<>(this.turmas);
        ArrayList<Sala> salasOrdenadas = new ArrayList<>(this.salas);

        turmasOrdenadas.sort((t1, t2) -> {
            if (t1.acessivel != t2.acessivel) {
                return t1.acessivel ? -1 : 1; 
            }
            if (t2.numAlunos != t1.numAlunos) {
                return Integer.compare(t2.numAlunos, t1.numAlunos);
            }
            return Integer.compare(t2.horarios.size(), t1.horarios.size());
        });

        salasOrdenadas.sort((s1, s2) -> Integer.compare(s1.capacidade, s2.capacidade));

        for (Turma turma : turmasOrdenadas) {
            for (Sala sala : salasOrdenadas) {
                if (alocar(turma, sala)) {
                    break; 
                }
            }
        }
    }

    public int getTotalTurmasAlocadas() {
        int count = 0;
        for (TurmaEmSala ts : this.ensalamento) {
            if (ts.sala != null) {
                count++;
            }
        }
        return count;
    }

    public int getTotalEspacoLivre() {
        int total = 0;
        for (TurmaEmSala ts : this.ensalamento) {
            if (ts.sala != null) {
                total += ts.sala.capacidade - ts.turma.numAlunos;
            }
        }
        return total;
    }

    private String gerarCabecalho() {
        return "Total de Salas: " + this.salas.size() + "\n" +
               "Total de Turmas: " + this.turmas.size() + "\n" +
               "Turmas Alocadas: " + getTotalTurmasAlocadas() + "\n" +
               "Espaços Livres: " + getTotalEspacoLivre();
    }

    public String relatorioResumoEnsalamento() {
        return gerarCabecalho();
    }

    public String relatorioTurmasPorSala() {
        StringBuilder sb = new StringBuilder(gerarCabecalho());
        
        for (Sala sala : this.salas) {
            sb.append("\n\n--- ").append(sala.getDescricao()).append(" ---");
            
            for (TurmaEmSala ts : this.ensalamento) {
                if (ts.sala == sala) {
                    sb.append("\n\n").append(ts.turma.getDescricao());
                }
            }
        }
        return sb.toString();
    }

    public String relatorioSalasPorTurma() {
        StringBuilder sb = new StringBuilder(gerarCabecalho());
        
        for (Turma turma : this.turmas) {
            sb.append("\n\n").append(turma.getDescricao());
            
            Sala salaAlocada = getSala(turma);
            if (salaAlocada != null) {
                sb.append("\nSala: ").append(salaAlocada.getDescricao());
            } else {
                sb.append("\nSala: SEM SALA");
            }
        }
        return sb.toString();
    }
}
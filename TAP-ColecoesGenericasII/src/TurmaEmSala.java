public class TurmaEmSala {

	public Turma turma;
    public Sala sala;

    public TurmaEmSala() {
        this(null, null); 
    }

    public TurmaEmSala(Turma turma, Sala sala) {
        this.turma = turma;
        this.sala = sala;
    }
}
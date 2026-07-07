public class EnsalamentoMain {
    public static void main(String[] args) {
        Ensalamento e = new Ensalamento();

        e.addSala(new Sala(6, 101, 50, true));
        e.addSala(new Sala(6, 102, 100, true));
        e.addSala(new Sala(6, 203, 50, false));
        e.addSala(new Sala(6, 204, 100, false));

        Turma t1 = new Turma("Técnicas de Programação", "Horácio Fernandes", 50, false);
        t1.addHorario(5); t1.addHorario(19); t1.addHorario(33); // ter, qui, sex às 14hs
        e.addTurma(t1);

        Turma t2 = new Turma("Laboratório de Programação C", "Edson Nascimento", 25, true);
        t2.addHorario(1); t2.addHorario(15); t2.addHorario(29); // seg, qua, sex às 8hs
        e.addTurma(t2);

        Turma t3 = new Turma("Algoritmos e Estrutura de Dados I", "Edleno Silva", 60, false);
        t3.addHorario(1); t3.addHorario(15); t3.addHorario(29); // seg, qua, sex às 8hs
        e.addTurma(t3);

        Turma t4 = new Turma("Redes de Computadores", "Edjair Souza", 70, true);
        t4.addHorario(2); t4.addHorario(16); // seg, qua às 10hs
        e.addTurma(t4);

        e.alocarTodas();

        System.out.println(e.relatorioTurmasPorSala());
    }
}
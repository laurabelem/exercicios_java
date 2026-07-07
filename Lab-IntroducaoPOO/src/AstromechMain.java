public class AstromechMain {
    public static void main(String[] args) {
        Mestre luke = new Mestre("Luke Skywalker", 19, "Alianca para Restauracao da Republica", "Jedi");
        Sensor sensorAzul = new Sensor("Azul", 512.0, 240);
        Conexao conexaoScomp = new Conexao("SCOMP Link", 1, 4096000); 
        
        Astromech r2d2 = new Astromech("R2-D2", luke, sensorAzul, conexaoScomp);
        
        System.out.println(r2d2.getDescricao());
    }
}
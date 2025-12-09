package padroescomportamentais.memento;

public class JogadorEstadoEmTreinamento implements JogadorEstado {

    private JogadorEstadoEmTreinamento() {};
    private static JogadorEstadoEmTreinamento instance = new JogadorEstadoEmTreinamento();
    public static JogadorEstadoEmTreinamento getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Em Treinamento";
    }

}

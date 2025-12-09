package padroescomportamentais.memento;

public class JogadorEstadoEmJogo implements JogadorEstado {

    private JogadorEstadoEmJogo() {};
    private static JogadorEstadoEmJogo instance = new JogadorEstadoEmJogo();
    public static JogadorEstadoEmJogo getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Em Jogo";
    }

}

package padroescomportamentais.memento;

public class JogadorEstadoRecuperando implements JogadorEstado {

    private JogadorEstadoRecuperando() {};
    private static JogadorEstadoRecuperando instance = new JogadorEstadoRecuperando();
    public static JogadorEstadoRecuperando getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Recuperando";
    }

}

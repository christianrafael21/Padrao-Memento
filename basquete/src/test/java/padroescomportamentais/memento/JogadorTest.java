package padroescomportamentais.memento;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JogadorTest {

    @Test
    void deveArmazenarEstados() {
        Jogador jogador = new Jogador();
        jogador.setEstado(JogadorEstadoEmTreinamento.getInstance());
        jogador.setEstado(JogadorEstadoEmJogo.getInstance());
        assertEquals(2, jogador.getEstados().size());
    }

    @Test
    void deveRetornarEstadoInicial() {
        Jogador jogador = new Jogador();
        jogador.setEstado(JogadorEstadoEmTreinamento.getInstance());
        jogador.setEstado(JogadorEstadoEmJogo.getInstance());
        jogador.restauraEstado(0);
        assertEquals(JogadorEstadoEmTreinamento.getInstance(), jogador.getEstado());
    }

    @Test
    void deveRetornarEstadoAnterior() {
        Jogador jogador = new Jogador();
        jogador.setEstado(JogadorEstadoEmTreinamento.getInstance());
        jogador.setEstado(JogadorEstadoLesionado.getInstance());
        jogador.setEstado(JogadorEstadoRecuperando.getInstance());
        jogador.setEstado(JogadorEstadoEmJogo.getInstance());
        jogador.restauraEstado(2);
        assertEquals(JogadorEstadoRecuperando.getInstance(), jogador.getEstado());
    }

    @Test
    void deveRetornarExcecaoIndiceInvalido() {
        try {
            Jogador jogador = new Jogador();
            jogador.restauraEstado(0);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Índice inválido", e.getMessage());
        }
    }

}

package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProxyTest {

    @Test
    void deveAdiarCarregamentoPesadoAteMomentoDoPlay() {
        ProxyAudioStream proxy = new ProxyAudioStream("musica_gigante_500mb.wav");

        assertFalse(proxy.isInstanciado());

        String resultado = proxy.reproduzir();

        assertTrue(proxy.isInstanciado());
        assertEquals("Tocando áudio Hi-Res: musica_gigante_500mb.wav", resultado);
    }
}
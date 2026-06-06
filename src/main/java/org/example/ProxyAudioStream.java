package org.example;

public class ProxyAudioStream implements AudioStream {
    private final String nomeArquivo;
    private RealAudioStream streamReal;

    public ProxyAudioStream(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    @Override
    public String reproduzir() {
        if (streamReal == null) {
            streamReal = new RealAudioStream(nomeArquivo);
        }
        return streamReal.reproduzir();
    }

    public boolean isInstanciado() {
        return streamReal != null;
    }
}
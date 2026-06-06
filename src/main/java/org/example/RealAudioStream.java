package org.example;

public class RealAudioStream implements AudioStream {
    private final String nomeArquivo;
    private boolean carregadoNaRam;

    public RealAudioStream(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
        this.carregarArquivoPesadoDoServidor();
    }

    private void carregarArquivoPesadoDoServidor() {
        this.carregadoNaRam = true;
    }

    @Override
    public String reproduzir() {
        return "Tocando áudio Hi-Res: " + nomeArquivo;
    }

    public boolean isCarregadoNaRam() {
        return carregadoNaRam;
    }
}
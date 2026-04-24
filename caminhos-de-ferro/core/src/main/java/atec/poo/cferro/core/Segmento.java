package atec.poo.cferro.core;

public class Segmento {
    // Um segmento é a ligação entre duas estações (ex: Lisboa -> Santarém)
    private Estacao origem;
    private String horaPartida;
    private Estacao destino;
    private String horaChegada;
    private int duracao;
    private double preco;

    public Segmento(Estacao origem, String horaPartida, Estacao destino, String horaChegada, int duracao, double preco) {
        this.origem = origem;
        this.horaPartida = horaPartida;
        this.destino = destino;
        this.horaChegada = horaChegada;
        this.duracao = duracao;
        this.preco = preco;
    }

    public Estacao getOrigem() {
        return origem;
    }

    public String getHoraPartida() {
        return horaPartida;
    }

    public Estacao getDestino() {
        return destino;
    }

    public String getHoraChegada() {
        return horaChegada;
    }

    public int getDuracao() {
        return duracao;
    }

    public double getPreco() {
        return preco;
    }
}
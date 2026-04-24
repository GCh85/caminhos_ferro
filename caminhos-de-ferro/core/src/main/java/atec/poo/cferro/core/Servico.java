package atec.poo.cferro.core;

import java.util.ArrayList;

public class Servico {
    private int id;
    private double precoTotal;
    private ArrayList<Segmento> segmentos; // A lista ordenada de troços da viagem

    public Servico(int id, double precoTotal) {
        this.id = id;
        this.precoTotal = precoTotal;
        this.segmentos = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public double getPrecoTotal() {
        return precoTotal;
    }

    public ArrayList<Segmento> getSegmentos() {
        return segmentos;
    }

    public void adicionarSegmento(Segmento s) {
        this.segmentos.add(s);
    }

    // Método Inteligente: A origem do serviço é a origem do PRIMEIRO segmento.
    public Estacao getEstacaoOrigem() {
        if (segmentos.isEmpty()) return null; // Proteção contra serviços vazios
        return segmentos.get(0).getOrigem();
    }

    // Método Inteligente: A hora de partida é a hora de partida do PRIMEIRO segmento.
    public String getHoraPartida() {
        if (segmentos.isEmpty()) return "";
        return segmentos.get(0).getHoraPartida();
    }

    // Método Inteligente: O destino do serviço é o destino do ÚLTIMO segmento.
    public Estacao getEstacaoDestino() {
        if (segmentos.isEmpty()) return null;
        return segmentos.get(segmentos.size() - 1).getDestino();
    }

    // Método Inteligente: A hora de chegada é a hora de chegada do ÚLTIMO segmento.
    public String getHoraChegada() {
        if (segmentos.isEmpty()) return "";
        return segmentos.get(segmentos.size() - 1).getHoraChegada();
    }

    // Calcula a duração total somando a duração de cada segmento
    public int getDuracaoTotal() {
        int total = 0;
        for(Segmento s : segmentos) {
            total += s.getDuracao();
        }
        return total;
    }
}
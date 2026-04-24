package atec.poo.cferro.core;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class CaminhoFerro {
    private Bilheteira _b;

    // Mapas para guardar os dados carregados do ficheiro
    private HashMap<Integer, Servico> servicos;
    // Mapa de Estações: Garante que não criamos estações duplicadas (ex: 10 objetos "Lisboa")
    private HashMap<String, Estacao> estacoes;

    public CaminhoFerro() {
        this._b = new Bilheteira();
        this.servicos = new HashMap<>();
        this.estacoes = new HashMap<>();
    }

    /**
     * Incrementa a data num número inteiro de dias
     * @param dias Número inteiro de dias a incrementar
     */
    public void incrementDate(int dias){
        this._b.incrementDate(dias);
    }

    public void importFile(String dataFile) throws IOException {
        Scanner ler = new Scanner(new File(dataFile));
        while (ler.hasNextLine()) {
            String linha = ler.nextLine();
            //Ignorar linha de comentários (#) no ficheiro
            if (linha.startsWith("#")) continue;
            String[] elementos = linha.split("\\|");
            switch (elementos[0]) {
                case "PASSENGER":
                    this.registrarPassageiro(elementos[1], LocalDate.parse(elementos[2]));
                    break;

                case "SERVICE":
                    // SERVICE|id|preco|hora1|estacao1|hora2|estacao2|...

                    // 1. Cria o serviço (validando ID e Preço)
                    if(!this.criarServico(elementos[1], elementos[2]))
                        break;

                    int id = Integer.parseInt(elementos[1]);

                    // 2. Loop para ler os segmentos (pares Hora/Estação)
                    // Começa no índice 3 e avança de 2 em 2
                    for (int i = 3; i < elementos.length-2; i+=2) {
                        this.adicionarSegmento(
                                id,
                                elementos[i],     // Hora Partida
                                elementos[i+1],   // Estação Partida
                                elementos[i+2],   // Hora Chegada
                                elementos[i+3]    // Estação Chegada
                        );
                    }
                    break;
            }
        }
    }

    // Método auxiliar para criar o serviço com segurança (try-catch)
    private boolean criarServico(String idStr, String precoStr) {
        try {
            int id = Integer.parseInt(idStr);
            double preco = Double.parseDouble(precoStr.replace(",", "."));

            Servico s = new Servico(id, preco);
            this.servicos.put(id, s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Método auxiliar para criar um segmento e adicioná-lo ao serviço
    private void adicionarSegmento(int idServico, String horaPartida, String nomeEstacaoPartida, String horaChegada, String nomeEstacaoChegada) {
        Servico s = this.servicos.get(idServico);
        if (s == null) return;

        // Obtém ou cria as estações (garante unicidade)
        Estacao origem = getOrCreateEstacao(nomeEstacaoPartida);
        Estacao destino = getOrCreateEstacao(nomeEstacaoChegada);

        // Calcula a duração do segmento
        LocalTime hPartida = LocalTime.parse(horaPartida);
        LocalTime hChegada = LocalTime.parse(horaChegada);
        int duracao = (int) ChronoUnit.MINUTES.between(hPartida, hChegada);

        // Ajuste para viagens que passam da meia-noite (ex: 23:00 -> 01:00)
        if (duracao < 0) duracao += 24 * 60;

        // Cria o segmento (Preço 0.0 conforme simplificação)
        Segmento seg = new Segmento(origem, horaPartida, destino, horaChegada, duracao, 0.0);
        s.adicionarSegmento(seg);
    }

    // Método Inteligente: "Dá-me a estação se existir, senão cria uma nova"
    private Estacao getOrCreateEstacao(String nome) {
        if (!this.estacoes.containsKey(nome)) {
            this.estacoes.put(nome, new Estacao(nome));
        }
        return this.estacoes.get(nome);
    }

    public int registrarPassageiro(String nome, LocalDate dataNascimento) {
        return this._b.registrarPassageiro(nome, dataNascimento);
    }

    // Recebe o id do Passegeiro que se quer consultar e vê com a Bilheteira
    public Passageiro getPassageiro(int id){
        return this._b.getPassageiro(id);
    }

    // Retorna a lista de passageiros
    public ArrayList<Passageiro> getPassageiros() {
        return this._b.getPassageiros();
    }

    // Métodos para Serviços e Estações

    public ArrayList<Estacao> getEstacoes() {
        return new ArrayList<>(this.estacoes.values());
    }

    public ArrayList<Servico> getServicos() {
        return new ArrayList<>(this.servicos.values());
    }

    public Servico getServico(int id) {
        return this.servicos.get(id);
    }

    // Busca uma estação pelo nome (com suporte a maiúsculas/minúsculas)
    public Estacao getEstacao(String nome) {
        // 1. Tenta a busca rápida e exata
        Estacao e = this.estacoes.get(nome);
        if (e != null) return e;

        // 2. Se falhar, tenta encontrar ignorando maiúsculas/minúsculas
        for (String chave : this.estacoes.keySet()) {
            if (chave.equalsIgnoreCase(nome)) {
                return this.estacoes.get(chave);
            }
        }
        return null;
    }

}
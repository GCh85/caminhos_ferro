package atec.poo.cferro.app.servicos;

import atec.poo.cferro.app.exceptions.AppNoSuchEstacaoException;
import atec.poo.cferro.core.CaminhoFerro;
import atec.poo.cferro.core.Estacao;
import atec.poo.cferro.core.Segmento;
import atec.poo.cferro.core.Servico;
import atec.poo.ui.Comando;
import atec.poo.ui.LerString;
import atec.poo.ui.exceptions.DialogException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DoShowServicosServemEstacao extends Comando<CaminhoFerro> {
    private LerString nomeEstacao;

    public DoShowServicosServemEstacao(CaminhoFerro caminhoFerro) {
        super(caminhoFerro, Labels.ShowServicosServemEstacao);
        this.nomeEstacao = new LerString(Labels.RequestNomeEstacao, null);
    }

    @Override
    public void executar() throws DialogException {
        // Pede o nome da estação
        ui.lerInput(this.nomeEstacao);
        String nome = this.nomeEstacao.getValor();

        // Validação da Estação
        Estacao e = getReceptor().getEstacao(nome);
        if (e == null) {
            throw new AppNoSuchEstacaoException(nome);
        }

        // Obtém todos os serviços
        ArrayList<Servico> servicos = getReceptor().getServicos();
        ArrayList<Servico> servicosFiltrados = new ArrayList<>();

        // Filtra: Serviços que servem esta estação
        for (Servico s : servicos) {
            boolean serve = false;

            // Verifica se é a origem do serviço
            if (s.getEstacaoOrigem().getNome().equalsIgnoreCase(e.getNome())) {
                serve = true;
            } else {
                // Se não é a origem, verifica se é destino de algum segmento
                for (Segmento seg : s.getSegmentos()) {
                    if (seg.getDestino().getNome().equalsIgnoreCase(e.getNome())) {
                        serve = true;
                        break; // Encontrou! Não precisa verificar mais segmentos deste serviço.
                    }
                }
            }

            if (serve) {
                servicosFiltrados.add(s);
            }
        }

        // Ordena por ID
        Collections.sort(servicosFiltrados, new Comparator<Servico>() {
            @Override
            public int compare(Servico s1, Servico s2) {
                return Integer.compare(s1.getId(), s2.getId());
            }
        });

        // Imprime
        ui.escreveLinha(Labels.listaServicosHeader(servicosFiltrados.size()));

        for (Servico s : servicosFiltrados) {
            ui.escreveLinha(Labels.listaServicosItem(
                    s.getId(),
                    s.getPrecoTotal(),
                    s.getEstacaoOrigem().getNome(),
                    s.getHoraPartida(),
                    s.getEstacaoDestino().getNome(),
                    s.getHoraChegada()
            ));
        }
    }
}
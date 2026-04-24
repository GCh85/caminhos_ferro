package atec.poo.cferro.app.servicos;

import atec.poo.cferro.app.exceptions.AppNoSuchEstacaoException;
import atec.poo.cferro.core.CaminhoFerro;
import atec.poo.cferro.core.Estacao;
import atec.poo.cferro.core.Servico;
import atec.poo.ui.Comando;
import atec.poo.ui.LerString;
import atec.poo.ui.exceptions.DialogException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DoShowServicosOrigemEm extends Comando<CaminhoFerro> {
    private LerString nomeEstacao;

    public DoShowServicosOrigemEm(CaminhoFerro caminhoFerro) {
        super(caminhoFerro, Labels.ShowServicosInicioEm);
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

        // Filtra: Só os que começam nesta estação
        for (Servico s : servicos) {
            if (s.getEstacaoOrigem().getNome().equalsIgnoreCase(e.getNome())) {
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
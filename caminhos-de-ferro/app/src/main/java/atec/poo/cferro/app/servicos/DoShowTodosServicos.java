package atec.poo.cferro.app.servicos;

import atec.poo.cferro.core.CaminhoFerro;
import atec.poo.cferro.core.Servico;
import atec.poo.ui.Comando;
import atec.poo.ui.exceptions.DialogException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DoShowTodosServicos extends Comando<CaminhoFerro> {

    public DoShowTodosServicos(CaminhoFerro caminhoFerro) {
        super(caminhoFerro, Labels.ShowTodosServicos);
    }

    @Override
    public void executar() throws DialogException {
        // Obtém a lista de serviços
        ArrayList<Servico> servicos = getReceptor().getServicos();

        // Ordena por ID crescente
        Collections.sort(servicos, new Comparator<Servico>() {
            @Override
            public int compare(Servico s1, Servico s2) {
                return Integer.compare(s1.getId(), s2.getId());
            }
        });

        // Imprime a lista
        ui.escreveLinha(Labels.listaServicosHeader(servicos.size()));

        for (Servico s : servicos) {
            // Usa os métodos inteligentes de servico para obter origem/destino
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
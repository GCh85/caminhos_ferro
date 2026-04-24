package atec.poo.cferro.app.servicos;

import atec.poo.cferro.app.exceptions.AppNoSuchServiceException;
import atec.poo.cferro.core.CaminhoFerro;
import atec.poo.cferro.core.Segmento;
import atec.poo.cferro.core.Servico;
import atec.poo.ui.Comando;
import atec.poo.ui.LerInteiro;
import atec.poo.ui.exceptions.DialogException;

public class DoShowSegmentosServico extends Comando<CaminhoFerro> {
    private LerInteiro id;

    public DoShowSegmentosServico(CaminhoFerro caminhoFerro) {
        super(caminhoFerro, Labels.ShowSegmentosServico);
        this.id = new LerInteiro(Labels.RequestServiceID);
    }

    @Override
    public void executar() throws DialogException {
        // Pede o ID
        ui.lerInput(this.id);
        int idServico = this.id.getValor();

        // Busca o serviço
        Servico s = getReceptor().getServico(idServico);

        // Validação
        if (s == null) {
            throw new AppNoSuchServiceException(idServico);
        }

        // Imprime o cabeçalho detalhado (inclui duração total)
        ui.escreveLinha(Labels.SegmentsDetailsHeader(
                s.getId(),
                s.getEstacaoOrigem().getNome(),
                s.getEstacaoDestino().getNome(),
                s.getPrecoTotal(),
                s.getDuracaoTotal()
        ));

        // Imprime cada segmento
        for (Segmento seg : s.getSegmentos()) {
            ui.escreveLinha(Labels.SegmentoDetailItem(
                    seg.getOrigem().getNome(),
                    seg.getHoraPartida(),
                    seg.getDestino().getNome(),
                    seg.getHoraChegada(),
                    seg.getDuracao(),
                    seg.getPreco()
            ));
        }
    }
}
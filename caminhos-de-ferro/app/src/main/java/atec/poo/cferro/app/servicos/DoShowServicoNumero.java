package atec.poo.cferro.app.servicos;

import atec.poo.cferro.app.exceptions.AppNoSuchServiceException;
import atec.poo.cferro.core.CaminhoFerro;
import atec.poo.cferro.core.Segmento;
import atec.poo.cferro.core.Servico;
import atec.poo.ui.Comando;
import atec.poo.ui.LerInteiro;
import atec.poo.ui.exceptions.DialogException;

public class DoShowServicoNumero extends Comando<CaminhoFerro> {
    private LerInteiro id;

    public DoShowServicoNumero(CaminhoFerro caminhoFerro) {
        super(caminhoFerro, Labels.ShowServicoNumero);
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

        // Imprime o cabeçalho
        ui.escreveLinha(Labels.ServiceDetailsHeader(s.getId(), s.getPrecoTotal()));

        // Imprime as estações e horários
        if (!s.getSegmentos().isEmpty()) {
            // Imprime a primeira estação (Origem do 1º segmento)
            Segmento primeiro = s.getSegmentos().get(0);
            ui.escreveLinha(Labels.SegmentoItem(primeiro.getHoraPartida(), primeiro.getOrigem().getNome()));

            // Imprime as estações de destino de todos os segmentos
            for (Segmento seg : s.getSegmentos()) {
                ui.escreveLinha(Labels.SegmentoItem(seg.getHoraChegada(), seg.getDestino().getNome()));
            }
        }
    }
}
package atec.poo.cferro.app.passageiros;
import atec.poo.cferro.app.exceptions.AppNoSuchPassengerException;
import atec.poo.cferro.core.CaminhoFerro;
import atec.poo.cferro.core.Passageiro;
import atec.poo.ui.Comando;
import atec.poo.ui.LerInteiro;
import atec.poo.ui.exceptions.DialogException;

import java.time.LocalDate;
import java.util.ArrayList;

public class DoShowPassenger extends Comando<CaminhoFerro> {
    // Objeto para ler o ID do passageiro (número inteiro)
    private LerInteiro id;

    //TODO: Completar
    public DoShowPassenger(CaminhoFerro caminhoFerro) {
        super(caminhoFerro, Labels.VER_PASSAGEIRO);
        //TODO: Completar
        this.id = new LerInteiro(Labels.ASK_ID_PASSAGEIRO);
    }

    @Override
    public void executar() throws DialogException {
        //TODO: Completar

        // Pede o ID ao utilizador
        ui.lerInput(this.id);
        int idPassageiro = this.id.getValor();

        // Tenta encontrar o passageiro no sistema
        Passageiro p = getReceptor().getPassageiro(idPassageiro);

        // Verifica se o passageiro existe
        if (p == null) {
            throw new AppNoSuchPassengerException(idPassageiro);
        }

        // Se o passageiro existe, formata os dados para mostrar no ecrã
        String outPassageiro = Labels.showPassageiro(
                p.getId(),
                p.getNome(),
                p.getDataNascimento().toString(),
                p.getIdade(),
                p.getCategoria(),
                p.getNumItinerarios(),
                p.getValorItinerarios()
        );

        // Imprime a ficha do passageiro
        ui.escreveLinha(outPassageiro);
    }
}
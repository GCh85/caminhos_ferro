package atec.poo.cferro.app.passageiros;

import atec.poo.cferro.app.exceptions.AppNoSuchPassengerException;
import atec.poo.cferro.core.CaminhoFerro;
import atec.poo.cferro.core.Passageiro;
import atec.poo.ui.Comando;
import atec.poo.ui.LerInteiro;
import atec.poo.ui.LerString;
import atec.poo.ui.exceptions.DialogException;

public class DoChangePassengerName extends Comando<CaminhoFerro> {
    //TODO: Completar

    // Objetos para ler o ID e o novo nome
    private LerInteiro id;
    private LerString novoNome;

    public DoChangePassengerName(CaminhoFerro caminhoFerro) {
        super(caminhoFerro, Labels.ALTERAR_NOME_PASSAGEIRO);
        //TODO: Completar

        // Prepara as perguntas
        this.id = new LerInteiro(Labels.ASK_ID_PASSAGEIRO);
        this.novoNome = new LerString(Labels.ASK_NOME_PASSAGEIRO, null);
    }

    @Override
    public void executar() throws DialogException {
        //TODO: Completar

        // Pede o ID do passageiro a alterar
        ui.lerInput(this.id);
        int idPassageiro = this.id.getValor();

        // Tenta encontrar o passageiro no sistema
        Passageiro p = getReceptor().getPassageiro(idPassageiro);

        // Verifica se o passageiro existe. Se for null, o passageiro não existe.
        if (p == null) {
            throw new AppNoSuchPassengerException(idPassageiro);
        }

        // Pede o novo nome agr que o passageiro ja existe
        ui.lerInput(this.novoNome);
        String nome = this.novoNome.getValor();

        // Altera o nome no objeto
        p.setNome(nome);

        // Mostra mensagem de sucesso
        ui.escreveLinha(Labels.passageiroAlterado(idPassageiro, nome));
    }
}

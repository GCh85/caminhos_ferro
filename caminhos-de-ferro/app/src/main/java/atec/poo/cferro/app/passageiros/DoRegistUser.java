package atec.poo.cferro.app.passageiros;

import atec.poo.cferro.core.CaminhoFerro;
import atec.poo.ui.Comando;
import atec.poo.ui.LerData;
import atec.poo.ui.LerString;
import atec.poo.ui.exceptions.DialogException;

import java.time.LocalDate;

public class DoRegistUser extends Comando<CaminhoFerro> {
    // Objetos para ler o nome e a data de nascimento do utilizador
    private LerString nome;
    private LerData dataNascimento;

    //TODO: Completar
    public DoRegistUser(CaminhoFerro cf) {
        // Define o título do menu
        super(cf, Labels.REGISTAR_PASSAGEIRO);

        // Prepara as perguntas a fazer (mas não as faz ainda)
        this.nome = new LerString(Labels.ASK_NOME_PASSAGEIRO, null);
        this.dataNascimento = new LerData(Labels.ASK_DATA_NASCIMENTO);
    }

    @Override
    public void executar() throws DialogException {
        //TODO: Completar

        // Pede os dados ao utilizador (mostra a pergunta e espera resposta)
        ui.lerInput(this.nome);
        ui.lerInput(this.dataNascimento);

        // Chama o CaminhoFerro para criar o passageiro com os dados lidos
        int id = this.getReceptor().registrarPassageiro(this.nome.getValor(), this.dataNascimento.getValor());

        // Mostra a mensagem de sucesso com o ID gerado
        ui.escreveLinha(Labels.passageiroCriado(id));
    }
}
package atec.poo.cferro.app.servicos;

import atec.poo.cferro.core.CaminhoFerro;
import atec.poo.cferro.core.Estacao;
import atec.poo.ui.Comando;
import atec.poo.ui.exceptions.DialogException;

import java.util.ArrayList;
import java.util.Collections;

public class DoShowTodasEstacoes extends Comando<CaminhoFerro> {
    public DoShowTodasEstacoes(CaminhoFerro caminhoFerro) {
        super(caminhoFerro, Labels.ShowEstacoes);
    }

    @Override
    public void executar() throws DialogException {
        // Obtém a lista de estações do sistema
        ArrayList<Estacao> estacoes = getReceptor().getEstacoes();

        // Ordena a lista alfabeticamente
        // O sort funciona automaticamente porque a classe Estacao implementa Comparable
        Collections.sort(estacoes);

        // Imprime o cabeçalho e a lista
        ui.escreveLinha(Labels.listaEstaçoesHeader(estacoes.size()));

        for (Estacao e : estacoes) {
            ui.escreveLinha(Labels.listaEstacoeItem(e.getNome()));
        }
    }
}
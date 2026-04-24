package atec.poo.cferro.app.passageiros;

import atec.poo.cferro.app.exceptions.AppNoPassengersFoundException;
import atec.poo.cferro.app.exceptions.AppNoPassengersRegisteredException;
import atec.poo.cferro.core.CaminhoFerro;
import atec.poo.cferro.core.Passageiro;
import atec.poo.ui.Comando;
import atec.poo.ui.LerString;
import atec.poo.ui.exceptions.DialogException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DoSearchPassengers extends Comando<CaminhoFerro> {
    //TODO: Completar

    // Objeto para ler o texto a pesquisar
    private LerString termoPesquisa;

    public DoSearchPassengers(CaminhoFerro caminhoFerro) {
        super(caminhoFerro, Labels.PESQUISAR_PASSAGEIROS);
        //TODO: Completar
        this.termoPesquisa = new LerString(Labels.ASK_TERMO_PESQUISA, null);
    }

    @Override
    public void executar() throws DialogException {
        //TODO: Completar

        // Pede a lista de todos os passageiros ao sistema
        ArrayList<Passageiro> todosPassageiros = getReceptor().getPassageiros();

        // Valida se o sistema está vazio. Se não houver passageiros registados, não vale a pena pesquisar
        if (todosPassageiros.isEmpty()) {
            throw new AppNoPassengersRegisteredException();
        }

        // Pede o termo de pesquisa ao utilizador
        ui.lerInput(this.termoPesquisa);
        String termo = this.termoPesquisa.getValor().toLowerCase();

        // Cria uma lista temporária para guardar os resultados encontrados
        ArrayList<Passageiro> passageirosEncontrados = new  ArrayList<>();

        // Algoritmo de Filtro (Pesquisa Linear)
        // Percorre todos os passageiros
        for (Passageiro p : todosPassageiros) {
            if (p.getNome().toLowerCase().contains(termo)) {
                passageirosEncontrados.add(p);
            }
        }

        // Valida se a pesquisa deu resultados. Se estiver vazia, significa que ninguém tem esse nome
        if (passageirosEncontrados.isEmpty()) {
            throw new AppNoPassengersFoundException(termo);
        }

        // Ordena os resultados encontrados por ID do menor para o maior
        Collections.sort(passageirosEncontrados, new Comparator<Passageiro>() {
            @Override
            public int compare(Passageiro p1, Passageiro p2) {
                return Integer.compare(p1.getId(), p2.getId());
            }
        });

        // Imprime o cabeçalho com o número de resultados
        ui.escreveLinha(Labels.listaPassageirosHeader(passageirosEncontrados.size()));

        // Percorre a lista de encontrados e imprime cada um
        for (Passageiro p : passageirosEncontrados) {
            ui.escreveLinha(Labels.listaPassageirosItem(
                    p.getId(),
                    p.getNome(),
                    p.getDataNascimento().toString(),
                    p.getIdade(),
                    p.getCategoria(),
                    p.getNumItinerarios(),
                    p.getValorItinerarios()
            ));
        }
    }
}
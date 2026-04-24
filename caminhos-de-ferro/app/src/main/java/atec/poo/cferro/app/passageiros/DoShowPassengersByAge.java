package atec.poo.cferro.app.passageiros;

import atec.poo.cferro.app.exceptions.AppNoPassengersRegisteredException;
import atec.poo.cferro.core.CaminhoFerro;
import atec.poo.cferro.core.Passageiro;
import atec.poo.ui.Comando;
import atec.poo.ui.exceptions.DialogException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DoShowPassengersByAge extends Comando<CaminhoFerro> {
    public DoShowPassengersByAge(CaminhoFerro caminhoFerro) {
        super(caminhoFerro, Labels.LISTAR_PASSAGEIROS_IDADE);
        //TODO: Completar
    }

    @Override
    public void executar() throws DialogException {
        //TODO: Completar

        // Pede a lista de todos os passageiros
        ArrayList<Passageiro> passageiros = getReceptor().getPassageiros();

        // Verifica se a lista está vazia
        if (passageiros.isEmpty()) {
            throw new AppNoPassengersRegisteredException();
        }

        // Ordena a lista por idades, do mais novo para o mais velho
        Collections.sort(passageiros, new Comparator<Passageiro>() {
            @Override
            public int compare(Passageiro p1, Passageiro p2) {
                int comparaData = p2.getDataNascimento().compareTo(p1.getDataNascimento());
                if (comparaData != 0) {
                    return comparaData;
                }
                return Integer.compare(p1.getId(), p2.getId());
            }
        });

        // Imprime o cabeçalho da lista
        ui.escreveLinha(Labels.listaPassageirosHeader(passageiros.size()));

        // Percorre a lista já ordenada e imprime cada passageiro
        for (Passageiro p : passageiros) {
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
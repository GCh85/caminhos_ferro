package atec.poo.cferro.app.passageiros;

import atec.poo.cferro.app.exceptions.AppNoPassengersRegisteredException;
import atec.poo.cferro.core.CaminhoFerro;
import atec.poo.cferro.core.Passageiro;
import atec.poo.ui.Comando;
import atec.poo.ui.exceptions.DialogException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DoListPassengersByTravels extends Comando<CaminhoFerro> {
    //TODO: Completar

    public DoListPassengersByTravels(CaminhoFerro caminhoFerro) {
        super(caminhoFerro, Labels.LISTAR_PASSAGEIROS_POR_VIAGENS);
        //TODO: Completar
    }

    @Override
    public void executar() throws DialogException {
        //TODO: Completar

        // Pede a lista de todos os passageiros
        ArrayList<Passageiro> passageiros = getReceptor().getPassageiros();

        // Verifica se está vazia
        if (passageiros.isEmpty()) {
            throw new AppNoPassengersRegisteredException();
        }

        // Ordena a lista por valor gasto, do menor para o maior. Comparator para definir a regra de ordenação
        Collections.sort(passageiros, new Comparator<Passageiro>() {
            @Override
            public int compare(Passageiro p1, Passageiro p2) {
                int comparaValor = Double.compare(p1.getValorItinerarios(), p2.getValorItinerarios());
                if (comparaValor != 0) {
                    return comparaValor;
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

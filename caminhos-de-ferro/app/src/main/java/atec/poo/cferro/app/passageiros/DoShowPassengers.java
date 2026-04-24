package atec.poo.cferro.app.passageiros;


import atec.poo.cferro.app.exceptions.AppNoPassengersRegisteredException;
import atec.poo.cferro.core.CaminhoFerro;
import atec.poo.cferro.core.Passageiro;
import atec.poo.ui.Comando;
import atec.poo.ui.exceptions.DialogException;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DoShowPassengers extends Comando<CaminhoFerro> {
    //TODO: Completar
    public DoShowPassengers(CaminhoFerro caminhoFerro) {
        super(caminhoFerro, Labels.LISTAR_PASSAGEIROS);
        //TODO: Completar
    }

    @Override
    public void executar() throws DialogException {
        //TODO: Completar

        // Pede a lista de todos os passageiros ao sistema
        ArrayList<Passageiro> passageiros = getReceptor().getPassageiros();

        // Verifica se a lista está vazia. Se não houver passageiros, lança um erro para o utilizador
        if (passageiros.isEmpty()) {
            throw new AppNoPassengersRegisteredException();
        }

        // Ordena a lista por nome (ordem afabetica)
        Collections.sort(passageiros, new Comparator<Passageiro>() {
            @Override
            public int compare(Passageiro p1, Passageiro p2) {
                int comparaNome = p1.getNome().compareTo(p2.getNome());
                if (comparaNome != 0) {
                    return comparaNome;
                }
                return Integer.compare(p1.getId(), p2.getId());
            }
        });

        // Imprime o cabeçalho da lista
        ui.escreveLinha(Labels.listaPassageirosHeader(passageiros.size()));

        // Percorre a lista já ordenada e imprime cada passageiro
        for (Passageiro p : passageiros) {
            ui.escreveLinha(Labels.listaPassageirosItem(p.getId(),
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
package atec.poo.cferro.core;
import java.time.LocalDate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;


public class Bilheteira {
    private LocalDate today;
    public static LocalDate TODAY;

    // Usei um HashMap para guardar os passageiros porque é mais rápido encontrar alguém pelo ID
    private HashMap<Integer, Passageiro> passageiros;

    // Contador para gerar IDs automáticos (1, 2, 3...)
    private int next_id;

    public Bilheteira() {
        this.today = LocalDate.of(2026, 1, 16);
        Bilheteira.TODAY = this.today;

        // Inicializa o mapa vazio e o contador a 1
        this.passageiros = new HashMap<>();
        this.next_id = 1;
    }

    public void incrementDate(int numDias) {
        if (numDias <= 0)
            return;
        this.today = this.today.plusDays(numDias);
        Bilheteira.TODAY = this.today;
    }

    // Cria um novo passageiro, guarda-o e devolve o seu ID
    public int registrarPassageiro(String nome, LocalDate dataNascimento) {
        // Cria o objeto com o ID atual
        Passageiro p = new Passageiro(this.next_id, nome, dataNascimento);

        // Guarda no mapa (chave = ID, valor = Passageiro)
        this.passageiros.put(p.getId(), p);

        // Prepara o ID para o próximo passageiro
        this.next_id++;

        return p.getId();
    }

    // Procura um passageiro pelo ID no mapa
    public Passageiro getPassageiro(int id) {
        return this.passageiros.get(id);
    }

    // Devolve uma lista com todos os passageiros (usado para as listagens)
    public ArrayList<Passageiro> getPassageiros() {
        return new ArrayList<>(this.passageiros.values());
    }
}
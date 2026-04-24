package atec.poo.cferro.core;

// "implements Comparable<Estacao>" é um contrato.
// Estamos a prometer ao Java que esta classe sabe comparar-se com outra Estação.
// Isto serve para podermos ordenar listas de estações automaticamente.
public class Estacao implements Comparable<Estacao> {
    private String nome;

    public Estacao(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome;
    }

    // Método obrigatório da interface Comparable.
    // É este método que o Collections.sort() vai chamar automaticamente "nos bastidores".
    // Define a "ordem natural" das estações (alfabética).
    @Override
    public int compareTo(Estacao o) {
        // Aqui delegamos o trabalho para a classe String.
        // A String já sabe comparar-se alfabeticamente.
        // Ex: "Aveiro".compareTo("Lisboa") dá negativo -> Aveiro fica antes.
        return this.nome.compareTo(o.getNome());
    }
}
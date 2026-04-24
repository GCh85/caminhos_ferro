package atec.poo.cferro.core;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;

public class Passageiro {
    // Atributos privados para proteger os dados (ninguém mexe diretamente)
    private int id;
    private String nome;
    private LocalDate dataNascimento;

    // Atributos extra pedidos no enunciado
    private String categoria;
    private int numItinerarios;
    private double valorItinerarios;

    // Construtor: Serve para criar um novo passageiro e preencher os dados iniciais
    public Passageiro(int id, String nome, LocalDate dataNascimento) {
        this.id = id;
        this.nome = nome;
        this.dataNascimento = dataNascimento;

        // Valores por defeito: todo o passageiro novo é "Normal" e tem 0 viagens
        this.categoria = "Normal";
        this.numItinerarios = 0;
        this.valorItinerarios = 0.0;
    }

    // Getters e Setters: Métodos para ler e alterar os dados privados

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    // Permite mudar o nome (usado no Ponto 6)
    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getNumItinerarios() {
        return numItinerarios;
    }

    public void setNumItinerarios(int numItinerarios) {
        this.numItinerarios = numItinerarios;
    }

    public double getValorItinerarios() {
        return valorItinerarios;
    }

    public void setValorItinerarios(double valorItinerarios) {
        this.valorItinerarios = valorItinerarios;
    }

    // Calcula a idade automaticamente comparando a data de nascimento com o dia de hoje
    public int getIdade() {
        return Period.between(dataNascimento, Bilheteira.TODAY).getYears();
    }
}
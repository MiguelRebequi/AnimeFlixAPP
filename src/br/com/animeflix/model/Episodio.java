package br.com.animeflix.model;

import java.util.ArrayList;
import java.util.List;

public class Episodio implements Classificavel {

    private int numero;
    private String nome;
    private int duracaoEmMinutos;
    private List<Double> avaliacoes;


    public Episodio(int numero, String nome, int duracaoEmMinutos) {
        this.numero = numero;
        this.nome = nome;
        this.duracaoEmMinutos = duracaoEmMinutos;
        this.avaliacoes = new ArrayList<>();

    }

    @Override
    public void avaliar(double nota) {
        this.avaliacoes.add(nota);
    }

    @Override
    public double getMedia() {
        if (avaliacoes.isEmpty()) return 0;
        double soma = 0;
        for (Double nota : avaliacoes) {
            soma += nota;
        }
        return soma / avaliacoes.size();
    }

    public int getTotalAvaliacoes() {
        return avaliacoes.size();
    }

    public int getNumero() {
        return numero;
    }

    public String getNome() {
        return nome;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    @Override
    public String toString() {
        return "Episódio " + numero + ": " + nome + " (" + duracaoEmMinutos + " min)";
    }
}

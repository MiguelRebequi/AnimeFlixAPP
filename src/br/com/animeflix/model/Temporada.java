package br.com.animeflix.model;

import java.util.ArrayList;
import java.util.List;

public class Temporada {

    private int numero;
    private String titulo;
    private List<Episodio> episodios;

    public Temporada(int numero) {
        this.numero = numero;
        this.episodios = new ArrayList<>();
    }


    public Temporada(int numero, String titulo) {
        this.numero = numero;
        this.titulo = titulo;
        this.episodios = new ArrayList<>();
    }


    public void adicionarEpisodio(Episodio episodio) {
        this.episodios.add(episodio);
    }


    public Episodio adicionarEpisodioRapido(int numero, String nome, int duracao) {
        Episodio novoEpisodio = new Episodio(numero, nome, duracao);
        this.episodios.add(novoEpisodio);

        return novoEpisodio;
    }

    public int getDuracaoEmMinutos() {
        int total = 0;
        for (Episodio ep : episodios) {
            total += ep.getDuracaoEmMinutos();
        }
        return total;
    }



    public int getQuantidadeEpisodios() {
        return episodios.size();
    }


    public double getMediaDaTemporada() {
        if (episodios.isEmpty()) return 0;

        double somaDasMedias = 0;
        int episodiosAvaliados = 0;

        for (Episodio ep : episodios) {

            if (ep.getTotalAvaliacoes() > 0) {
                somaDasMedias += ep.getMedia();
                episodiosAvaliados++;
            }
        }

        if (episodiosAvaliados == 0) return 0;
        return somaDasMedias / episodiosAvaliados;
    }


    public int getNumero() {
        return numero;
    }

    public List<Episodio> getEpisodios() {
        return episodios;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}
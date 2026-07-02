package br.com.animeflix.model;

import java.util.ArrayList;
import java.util.List;

public class AnimeSerie extends Anime {

    private List<Temporada> temporadas;
    private boolean ativa;


    public AnimeSerie(String nome, int ano, boolean incluidoNoPlano) {
        super(nome, ano, incluidoNoPlano);
        this.temporadas = new ArrayList<>();
        this.ativa = true;
    }



    public void adicionarTemporada(Temporada temporada) {
        this.temporadas.add(temporada);
    }



    @Override
    public int getDuracaoEmMinutos() {
        int duracaoTotal = 0;

        for (Temporada t : temporadas) {
            duracaoTotal += t.getDuracaoEmMinutos();
        }
        return duracaoTotal;
    }



    public int getTotalEpisodios() {
        int total = 0;
        for (Temporada t : temporadas) {
            total += t.getQuantidadeEpisodios();
        }
        return total;
    }

    public int getQuantidadeTemporadas() {
        return temporadas.size();
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void finalizar() {
        this.ativa = false;
    }
}
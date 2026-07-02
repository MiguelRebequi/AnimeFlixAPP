package br.com.animeflix.util;

import br.com.animeflix.model.Anime;

import java.util.ArrayList;
import java.util.List;

public class CalculadoraDeTempo {
    private int tempoTotal;
    private List<Anime> listaDeReproducao = new ArrayList<>();

    public int getTempoTotal() {
        return tempoTotal;
    }

    public void incluir(Anime anime) {
        this.listaDeReproducao.add(anime);
        tempoTotal += anime.getDuracaoEmMinutos();
    }

    public List<Anime> getListaDeReproducao() {
        return listaDeReproducao;
    }
}

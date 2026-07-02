package br.com.animeflix.util;

import br.com.animeflix.model.Anime;
import br.com.animeflix.model.Categoria;
import br.com.animeflix.model.Classificavel;

import java.util.*;

public class Filtro {
    public void filtrar(Classificavel classificavel) {
        if (classificavel.getMedia() >= 8) {
            System.out.println("--- ⭐ RECOMENDAÇÃO DE OURO ⭐ ---");
            System.out.println("Este item tem uma avaliação excelente!");
            System.out.println("Média: " + classificavel.getMedia());
        } else if (classificavel.getMedia() >= 6) {
            System.out.println("--- 👍 Vale a pena assistir ---");
            System.out.println("Média: " + classificavel.getMedia());
        } else {
            System.out.println("--- 👎 Coloque na lista para depois ---");
            System.out.println("Média: " + classificavel.getMedia());
        }
    }

    public List<Anime> filtrarPorCategoria(List<Anime> catalogo, Categoria categoriaBuscada) {

        List<Anime> resultado = new ArrayList<>();

        System.out.println("--- Buscando animes da categoria: " + categoriaBuscada.name() + " ---");

        for (Anime anime : catalogo) {
            // A mágica acontece aqui: "contains" verifica se a categoria está na lista do anime
            if (anime.getCategorias().contains(categoriaBuscada)) {
                resultado.add(anime);
            }
        }

        if (resultado.isEmpty()) {
            System.out.println("Nenhum anime encontrado para esta categoria.");
        } else {
            System.out.println("Encontrados: " + resultado.size() + " animes.");
        }

        return resultado;
    }

    public List<Anime> buscaPorAno(List<Anime> catalogo, int anoBuscada) {
        List<Anime> resultado = new ArrayList<>();

        System.out.println("--- Buscando animes por ano: " + anoBuscada + " ---");

        for (Anime anime : catalogo) {
            if(anime.getAnoDeLancamento() > anoBuscada) {
                resultado.add(anime);
            }
        }

        if (resultado.isEmpty()) {
            System.out.println("Nenhum anime encontrado em " + anoBuscada);
        } else {
            System.out.println("Encontrados: " + resultado.size() + " animes.");
        }
        return resultado;
    }

    public void ordenarPorAno(List<Anime> catalogo) {
        List<Anime> resultado = new ArrayList<>(catalogo);
        resultado.sort(Anime.PorAno);
        System.out.println("--- Buscando animes por ano: " + resultado.size() + " ---");
        resultado.forEach(System.out::println);
    }

    public void ordenarPorNome(List<Anime> catalogo) {
        List<Anime> resultado = new ArrayList<>(catalogo);
        Collections.sort(resultado);
        System.out.println("--- Buscando animes por nome: " + resultado.size() + " ---");
        resultado.forEach(System.out::println);
    }
}

package br.com.animeflix.app;

import br.com.animeflix.model.*;
import br.com.animeflix.text.TextLog;
import br.com.animeflix.util.AvaliadorDeMidia;
import br.com.animeflix.util.Filtro;

import java.util.ArrayList;
import java.util.List;

public class AnimeFlixApp {
    // Atributos do AnimeFlixApp
    private final List<Anime> catalogo;
    private final Filtro filtro;
    private final TextLog textLog;

    // Construtor: Inicializar os objetos utilizados no *App*
    public AnimeFlixApp() {
        catalogo = new ArrayList<>();
        filtro = new Filtro();
        textLog = new TextLog();
    }

    public void iniciar(){

        // Carregar os dados
        inicializarDados();

        // Executar a lógicas de negócios
//        executarBuscasAutomaticas();
    }

    // Futuramente esse método será para carregar os dados no Banco de Dados
    public void inicializarDados() {

        // =================================================================================
        //                             ANIME SÉRIE 1: BOKU NO HERO
        // =================================================================================
        AnimeSerie bokuNoHero = new AnimeSerie("Boku no Hero", 2016, true);
        Temporada temporada1 = new Temporada(1);

        // --- ADICIONANDO EPISÓDIOS COM ---
        Episodio ep1 = temporada1.adicionarEpisodioRapido(1, "Izuku Midoriya: A Origem", 24);
        Episodio ep2 = temporada1.adicionarEpisodioRapido(2, "O Que é Preciso Para Ser um Herói", 24);
        Episodio epFinal = temporada1.adicionarEpisodioRapido(3, "Batalha Final Estendida", 50);

        bokuNoHero.adicionarTemporada(temporada1);

        // --- ADICIONAR GÊNEROS ---
        bokuNoHero.adicionarCategoria(Categoria.SHONEN);
        bokuNoHero.adicionarCategoria(Categoria.ADVENTURE);
        bokuNoHero.adicionarCategoria(Categoria.FANTASY);
        bokuNoHero.adicionarCategoria(Categoria.SCI_FI);
        bokuNoHero.adicionarCategoria(Categoria.ACTION);

        // --- AVALIAÇÃO ESPECÍFICA (Usando as variáveis que capturamos acima) ---
        ep1.avaliar(8);
        ep2.avaliar(9);
        epFinal.avaliar(10);

        // --- AVALIAÇÃO GERAL E EXIBIÇÃO ---
        AvaliadorDeMidia.avaliar(bokuNoHero);

        textLog.exibirFichaTecnica(bokuNoHero);
        textLog.estimativaDeMaratona(bokuNoHero);

        filtro.filtrar(bokuNoHero);

        catalogo.add(bokuNoHero);
        // =================================================================================
        //                             ANIME FILME: DEMON SLAYER
        // =================================================================================
        AnimeFilme demonSlayer = new AnimeFilme("Demon Slayer: Castelo Infinito", 2025, true, true, 155);


        demonSlayer.adicionarCategoria(Categoria.SHONEN);
        demonSlayer.adicionarCategoria(Categoria.ADVENTURE);
        demonSlayer.adicionarCategoria(Categoria.DARK_FANTASY);
        demonSlayer.adicionarCategoria(Categoria.ACTION);

        AvaliadorDeMidia.avaliar(demonSlayer);

        textLog.exibirFichaTecnica(demonSlayer);
        textLog.estimativaDeMaratona(demonSlayer);
        filtro.filtrar(demonSlayer);

        catalogo.add(demonSlayer);
        // =================================================================================
        //                             ANIME OVA: GUNDAM
        // =================================================================================
        AnimeOVA gundam = new AnimeOVA("Gundam Unicorn", 2010, true, "Gundam");


        gundam.adicionarParte(58);
        gundam.adicionarParte(62);
        gundam.adicionarParte(90);

        gundam.adicionarCategoria(Categoria.SHONEN);
        gundam.adicionarCategoria(Categoria.MECHA);
        gundam.adicionarCategoria(Categoria.MILITARY);
        gundam.adicionarCategoria(Categoria.ACTION);

        textLog.exibirFichaTecnica(gundam);

        catalogo.add(gundam);
        // =================================================================================
        //                             ANIME SÉRIE 2: SPY X FAMILY
        // =================================================================================
        AnimeSerie spyFamily = new AnimeSerie("Spy x Family", 2022, true);


        Temporada temporada1SPY = new Temporada(1);

        // --- REUTILIZANDO A LÓGICA DO HELPER ---
        Episodio ep1SPY = temporada1SPY.adicionarEpisodioRapido(1, "Operação Strix", 24);
        Episodio ep2SPY = temporada1SPY.adicionarEpisodioRapido(2, "Como Garantir uma Esposa", 24);
        Episodio epFinalSPY = temporada1SPY.adicionarEpisodioRapido(3, "Fim da Missão", 50);

        spyFamily.adicionarTemporada(temporada1SPY);

        // --- CATEGORIAS ---
        // Ajustei as categorias para bater com Spy x Family (Comédia/Slice of Life)
        spyFamily.adicionarCategoria(Categoria.SHONEN);
        spyFamily.adicionarCategoria(Categoria.COMEDY);
        spyFamily.adicionarCategoria(Categoria.SLICE_OF_LIFE);
        spyFamily.adicionarCategoria(Categoria.ACTION);

        // --- AVALIAÇÃO ESPECÍFICA ---
        ep1SPY.avaliar(10);
        ep2SPY.avaliar(9);
        epFinalSPY.avaliar(7);

        // --- AVALIAÇÃO GERAL ---
        AvaliadorDeMidia.avaliar(spyFamily);

        textLog.exibirFichaTecnica(spyFamily);
        textLog.estimativaDeMaratona(spyFamily);
        filtro.filtrar(spyFamily);

        catalogo.add(spyFamily);

        for (Anime item : catalogo) {
            System.out.println(item.toString());
        }

        filtro.ordenarPorNome(catalogo);


    }

    private void executarBuscasAutomaticas() {
        processarBusca(Categoria.SHONEN);
        processarBusca(Categoria.COMEDY);
        processarBusca(Categoria.TERROR);
    }


    private void processarBusca(Categoria categoria) {
        List<Anime> resultados = filtro.filtrarPorCategoria(this.catalogo, categoria);
        String titulo = "Resultados para: " + categoria.getNomeFormatado();
        textLog.exibirResultadosDaBusca(resultados, titulo);
    }
}

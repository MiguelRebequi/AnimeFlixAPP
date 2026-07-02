package br.com.animeflix.app;

public class Main {
    public static void main(String[] args) {
//        System.out.println("--- Detalhes Finos ---");
//        System.out.println("Duração Real da S1: " + temporada1.getDuracaoEmMinutos() + " min");
//        System.out.println("Nota do Ep Final: " + epFinal.getMedia());
        // Instancia a aplicação
        AnimeFlixApp app = new AnimeFlixApp();

        // Dá a partida
        app.iniciar();
    }
}
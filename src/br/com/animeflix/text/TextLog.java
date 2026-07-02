package br.com.animeflix.text;


import br.com.animeflix.config.InfoSistema;
import br.com.animeflix.model.*;
import br.com.animeflix.util.CalculadoraDeTempo;
import br.com.animeflix.util.CalcularEstrela;

import java.util.ArrayList;
import java.util.List;

public class TextLog {

    public String intro() {
        return "Esse é " + InfoSistema.getNomeDaMarca() + "!";
    }

    public String categoriasFormatado(Anime anime) {
        if (anime.getCategorias().isEmpty()) {
            return "Gêneros: Não definidos";
        }


        List<String> nomesDasCategorias = new ArrayList<>();

        for (Categoria c : anime.getCategorias()) {
            // Pegamos aquele nome bonito que você definiu no Enum (ex: "Para meninos adolescentes")
            // Ou, se preferir o nome curto da enum, use c.name()
            nomesDasCategorias.add(c.name());
        }

        // Junta tudo com uma barra vertical e espaços
        return "Tags: " + String.join(" | ", nomesDasCategorias);
    }

    public String nomeFormatado(Anime anime) {
        return "Nome: " + anime.getNome();
    }

    public String anoFormatado(Anime anime) {
        return "Ano de lançamento: " + anime.getAnoDeLancamento();
    }

    public String mediaFormatado(Anime anime) {
        return String.format(
                "Nota do público: %.1f (%d Reviews)",
                anime.getMedia(),
                anime.getQuantidadeReviews()
        );
    }

    public String estrelaFormatado(Anime anime) {
        int estrelas = (int) (anime.getMedia() / 2);
        return "Estrelas: " + CalcularEstrela.contadorEstrela(estrelas);
    }

    public String sinopseFormatado(Anime anime) {
        if (anime.getSinopse() == null || anime.getSinopse().equals("")) {
            return "Sem sinopse (Temporariamente)";
        }
        return  anime.getSinopse();
    }

    private String detalhesEspecificos(Anime anime) {

        // Verifica se é FILME
        if (anime instanceof AnimeFilme) {
            // "Casting": Transforma a variável genérica em específica para acessar métodos do filho
            AnimeFilme filme = (AnimeFilme) anime;
            return "Tipo: Filme | Duração: " + filme.getDuracaoEmMinutos() + " min";
        }

        // Verifica se é SÉRIE
        else if (anime instanceof AnimeSerie) {
            AnimeSerie serie = (AnimeSerie) anime;
            return "Tipo: Série | Temporadas: " + serie.getQuantidadeTemporadas() +
                    " | Eps Totais: " + serie.getTotalEpisodios() + " | Duração Total: " + serie.getDuracaoEmMinutos() + " min";
        }

        // Verficia se é um OVA

        else if (anime instanceof AnimeOVA) {
            AnimeOVA ova = (AnimeOVA) anime;

            return "Tipo: OVA | " + ova.getDescricaoContexto() +
                    " | Partes: " + ova.getQuantidadeDePartes();
        }

        // Caso padrão (útil se você criar AnimeOVA depois)
        return "Tipo: Anime Padrão";
    }



    public String fichaTecnicaFormatado(Anime anime) {
        return """
                
                %s
                %s
                %s
                %s
                %s
                %s
                %s
                %s
                %s 
                """.formatted(
                intro(),
                nomeFormatado(anime),
                categoriasFormatado(anime),
                anoFormatado(anime),
                sinopseFormatado(anime),
                detalhesEspecificos(anime), // Verifica o tipo de anime
                mediaFormatado(anime),
                estrelaFormatado(anime),
                estimativaDeMaratona(anime)
        );
    }

    public String apresentarFormatado(Anime anime) {
        return """
                %s
                %s
                %s
                %s
                """.formatted(
                nomeFormatado(anime),
                anoFormatado(anime),
                detalhesEspecificos(anime), // Verifica o tipo de anime
                sinopseFormatado(anime)
        );
    }

    // ... métodos anteriores (intro, nomeFormatado, etc) ...

    private String formatarTempoMaratona(int totalMinutos) {
        if (totalMinutos <= 0) return "Duração desconhecida.";

        int diasDiretos = totalMinutos / 1440;
        int horasRestantes = (totalMinutos % 1440) / 60;
        int diasCasual = totalMinutos / 40;
        int diasMaratona = totalMinutos / 240;
        String textoMaratona = (diasMaratona == 0) ? "Termina hoje" : diasMaratona + " dias";

        return """
                --- ESTIMATIVA DE TEMPO ---
                🧟 Modo Zumbi (Non-stop): %d dias e %d horas
                💼 Modo Casual (40min/dia): %d dias
                🔥 Modo Maratona (4h/dia): %s
                """.formatted(diasDiretos, horasRestantes, diasCasual, textoMaratona);
    }

    // ===== MÉTODOS PÚBLICOS =====

    // 1. Para um único Anime
    public String estimativaDeMaratona(Anime anime) {
        int minutos = anime.getDuracaoEmMinutos();
        // Lógica especial de Filme continua aqui se quiser, ou adapta no privado
        if (minutos <= 180) {
            int horas = minutos / 60;
            int min = minutos % 60;
            return "🕒 Tempo de sessão: %dh %dmin".formatted(horas, min);
        }
        return formatarTempoMaratona(minutos);
    }

    // 2. Para vários Animes
    public void apresentarRelatorioCalculadora(CalculadoraDeTempo calculadora) {
        System.out.println("====== SEU CARRINHO DE ANIMES ======");

        // Exibe lista individual
        for (Anime anime : calculadora.getListaDeReproducao()) {
            System.out.println("- " + anime.getNome() + ": " + anime.getDuracaoEmMinutos() + " min");
        }

        System.out.println("------------------------------------");
        System.out.println("TOTAL ACUMULADO: " + calculadora.getTempoTotal() + " minutos");

        // Chama a lógica de formatação passando o total da calculadora
        System.out.println(formatarTempoMaratona(calculadora.getTempoTotal()));
    }

    // MÉTODOS SEM RETORNO
    public void exibirFichaTecnica(Anime anime) {
        System.out.println(fichaTecnicaFormatado(anime));
    }

    public void exibirApresentacao(Anime anime) {
        System.out.println(apresentarFormatado(anime));
    }




    public void exibirResultadosDaBusca(List<Anime> listaDeResultados, String tituloDaBusca) {
        System.out.println("\n==========================================");
        System.out.println("🔍 RELATÓRIO DE BUSCA: " + tituloDaBusca);
        System.out.println("==========================================");

        if (listaDeResultados.isEmpty()) {
            System.out.println("🚫 Nenhum anime encontrado com esses critérios.");
            System.out.println("==========================================");
            return;
        }

        System.out.println("Encontrados: " + listaDeResultados.size() + " itens.\n");

        for (Anime anime : listaDeResultados) {
            // Reutilizamos o método de apresentação que já existe!
            exibirApresentacao(anime);
            System.out.println("------------------------------------------");
        }
    }
}



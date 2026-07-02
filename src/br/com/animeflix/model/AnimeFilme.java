package br.com.animeflix.model;

public class AnimeFilme extends Anime {

    private int duracaoMinutos;
    private boolean emExibicao;
    private String diretor;

    public AnimeFilme(String titulo, int anoLancamento, boolean incluidoNoPlano,
                      boolean emExibicao, int duracaoMinutos){
        super(titulo, anoLancamento, incluidoNoPlano);
        this.duracaoMinutos = duracaoMinutos;
        this.emExibicao = emExibicao;
    }

    @Override
    public int getDuracaoEmMinutos() {
        // No filme, apenas retornamos o valor armazenado
        return this.duracaoMinutos;
    }

    public boolean isEmExibicao() {
        return emExibicao;
    }

    public void setEmExibicao(boolean emExibicao) {
        this.emExibicao = emExibicao;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {}


}

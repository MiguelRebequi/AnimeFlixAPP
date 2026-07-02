package br.com.animeflix.model;

import java.util.ArrayList;
import java.util.List;

public class AnimeOVA extends Anime {
    private List<String> universosRelacionados;

    private List<Integer> duracaoDasPartes;

    public AnimeOVA(String nome, int ano, boolean incluidoNoPlano, String universoPrincipal) {
        super(nome, ano, incluidoNoPlano);

        this.universosRelacionados = new ArrayList<>();
        this.universosRelacionados.add(universoPrincipal);

        this.duracaoDasPartes = new ArrayList<>();
    }

    public void adicionarParte(int duracaoEmMinutos) {
        this.duracaoDasPartes.add(duracaoEmMinutos);
    }

    public void adicionarUniverso(String universo) {
        this.universosRelacionados.add(universo);
    }

    public String getDescricaoContexto() {
        if (universosRelacionados.size() > 1) {
            String nomesJuntos = String.join("& ", universosRelacionados);
            return "Crossover Entre universos os universos: " + nomesJuntos;
        }
        return "Especial do universo:  " + universosRelacionados.get(0);
    }

    @Override
    public int getDuracaoEmMinutos() {
        int total = 0;
        for (Integer duracao : duracaoDasPartes) {
            total += duracao;
        }
        return total;
    }
    public int getQuantidadeDePartes() {
        return duracaoDasPartes.size();
    }
}

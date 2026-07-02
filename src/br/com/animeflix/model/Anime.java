package br.com.animeflix.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public abstract class Anime implements Classificavel, Comparable<Anime> {

    private String nome;
    private String sinopse;
    private String autor = "Desconhecido";
    private int anoDeLancamento;
    private boolean incluidoNoPlano;
    private List<Categoria> categorias;

    // 2. MUDE O ATRIBUTO: De vetor [] para Lista dinâmica
    // Usamos 'Double' (com D maiúsculo) pois Listas não aceitam tipos primitivos
    private List<Double> notas;

    protected Anime(String nome, int anoDeLancamento, boolean IncluidoNoPlano) {
        this.nome = nome;
        this.anoDeLancamento = anoDeLancamento;
        this.incluidoNoPlano = IncluidoNoPlano;

        // Inicializar as listas
        this.notas = new ArrayList<>();
        this.categorias = new ArrayList<>();
    }

    @Override
    public void avaliar(double nota) {
        this.notas.add(nota); // Adiciona a nota na lista
    }

    // ===== CONTRATO =====


    public List<Categoria> getCategorias() {
        return categorias;
    }

    public String getNome() {
        return nome;
    }

    public String getSinopse() {
        return sinopse;
    }

    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    // Ajuste: .length vira .size()
    public int getQuantidadeReviews() {
        return notas.size();
    }

    public boolean isIncluidoNoPlano() {
        return incluidoNoPlano;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public double getMedia() {
        if (notas.isEmpty()) return 0;

        double soma = 0;
        for (Double n : notas) {
            soma += n;
        }
        return soma / notas.size();
    }

    public void adicionarCategoria(Categoria novaCategoria) {
        if(!this.categorias.contains(novaCategoria)) {
            this.categorias.add(novaCategoria);
        } else{
            System.out.println("Aviso: A categoria " + novaCategoria + " já foi adicionada.");
        }
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public void setIncluidoNoPlano(boolean incluidoNoPlano) {
        this.incluidoNoPlano = incluidoNoPlano;
    }



    public void setAutor(String autor) {
        this.autor = autor;
    }

    public abstract int getDuracaoEmMinutos();

    @Override
    public String toString() {
        return "\nObra: " + this.getNome() + " (" +  this.getAnoDeLancamento() + ")" + "\nAutor: " + this.getAutor();
    }

    // O CompareTo é explicar qual critério será considerado para fazer a comparação
    @Override
    public int compareTo(Anime outroAnime) {
        return this.getNome().compareTo(outroAnime.getNome());
    }

    public static Comparator<Anime> PorAno = Comparator.comparingInt(Anime::getAnoDeLancamento);
}


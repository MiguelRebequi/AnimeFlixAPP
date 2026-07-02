package br.com.animeflix.util;

public class Condicional {
    public static void main(String[] args) {
        // O ano de lançamento do filme
        int anoDeLancamento = 2019;
        // Esse filme precisa ter um plano?
        boolean incluidoNoPlano = false;
        String tipoPlano = "free";
        // Nota do filme
        double notaDoFilme = 8.1;

        if (incluidoNoPlano && tipoPlano.equals("plus")) {
            System.out.println("Filme liberado, incluido no plano");
        } else{
            System.out.println("Para acessar o filme, não se esqueça de pagar o plano de assinatura");
        }
        if (anoDeLancamento > 2022) {
            System.out.println("O Filme é recente");
        } else {
            System.out.println("O Filme não é recente");
        }
        if (notaDoFilme > 8.0) {
            System.out.println("Filme com uma boa avaliação pelo público");
        } else {
            System.out.println("Filme tem uma avaliação baixo das esxpectativas do público");
        }
    }
}

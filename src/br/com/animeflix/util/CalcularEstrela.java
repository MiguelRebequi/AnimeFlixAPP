package br.com.animeflix.util;

public class CalcularEstrela {
    private static final String ESTRELA_ICON = "⭐";


    public static String contadorEstrela(int estrela) {
        if (estrela <= 0) {
            return "";
        }
        if (estrela > 5) {
            estrela = 5;
        }
        return ESTRELA_ICON.repeat(estrela);
    }
}
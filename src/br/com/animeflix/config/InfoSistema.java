package br.com.animeflix.config;

public class InfoSistema {
    private static final String NOME_DA_MARCA = "AnimeFlix";
    private static final int ANO_DE_LANCAMENTO = 2025;
    private static final String DONO = "Miguel";

    public static String getNomeDaMarca() {
        return NOME_DA_MARCA;
    }

    public static int getAnoDeLancamento() {
        return ANO_DE_LANCAMENTO;
    }

    public static String getDono() {
        return DONO;
    }
}

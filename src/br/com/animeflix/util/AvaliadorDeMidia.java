package br.com.animeflix.util;

import br.com.animeflix.model.Anime;
import java.util.Scanner;

public class AvaliadorDeMidia {

    private static final int QTD_PADRAO_NOTAS = 3;

    private static double lerNotaUnica() {
        Scanner sc = new Scanner(System.in);
        double nota;

        while (true) {
            // Tirei o texto "Digite a nota" daqui para controlar melhor no loop abaixo
            // Mas a lógica de tratamento é 100% a sua
            String entrada = sc.next().replace(",", ".");

            try {
                nota = Double.parseDouble(entrada);

                if (nota >= 0 && nota <= 10) {
                    return nota; // Retorna a nota limpa e validada
                } else {
                    System.out.println("Erro: digite uma nota entre 0 e 10.");
                    System.out.print("Tente novamente: ");
                }

            } catch (NumberFormatException e) {
                System.out.println("Erro: digite um número válido.");
                System.out.print("Tente novamente: ");
            }
        }
    }

    public static void avaliar(Anime anime) {
        avaliar(anime, QTD_PADRAO_NOTAS);
    }

    public static void avaliar(Anime anime, int quantidade) {
        
        System.out.println("--- Avaliando: " + anime.getNome() + " ---");

        for (int i = 0; i < quantidade; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            
            // Chama o SEU método de validação
            double notaValida = lerNotaUnica(); 
            
            // Joga direto para dentro da lista do objeto
            anime.avaliar(notaValida);
        }
        
        System.out.println("Avaliações registradas com sucesso!\n");
    }
}
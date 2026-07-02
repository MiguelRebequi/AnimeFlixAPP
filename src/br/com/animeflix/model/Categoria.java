package br.com.animeflix.model;

public enum Categoria {
    // Demografias (Público-alvo)
    SHONEN("Para meninos adolescentes"),          // Voltado para o público masculino jovem (foco em ação/amizade).
    SHOUJO("Para meninas adolescentes"),          // Voltado para o público feminino jovem (foco em romance/emoções).
    SEINEN("Para homens adultos"),                // Público masculino adulto (temas complexos, violência ou política).
    JOSEI("Para mulheres adultas"),               // Público feminino adulto (romance realista e cotidiano maduro).
    KODOMOMUKE("Para crianças"),                  // Conteúdo estritamente infantil e educativo.

    // Temas e Subgêneros
    ACTION("Ação e combates intensos"), // Focado em lutas, perseguições e cenas de impacto físico constante.
    ISEKAI("Transportado para outro mundo"),      // Personagem transportado ou reencarnado em outro mundo.
    MECHA("Robôs gigantes"),                      // Focado em robôs gigantes e tecnologia de combate.
    MILITARY("Temas militares e de guerra"), // Focado em exércitos, estratégias de combate e hierarquia militar.
    HISTORICAL("Baseado em fatos ou épocas reais"), // Obras ambientadas em períodos históricos autênticos, com fidelidade aos costumes de época.
    MAHOU_SHOUJO("Garotas mágicas"),              // Garotas mágicas que ganham poderes para combater o mal.
    SLICE_OF_LIFE("Cotidiano e realismo"),        // "Fatia de vida"; foca no cotidiano comum e realismo.
    ECCHI("Comédia com apelo sexual"),            // Comédia com forte conotação sexual leve ou apelo visual.
    YAOI("Romance entre homens"),                 // Romance afetivo entre homens (com conteúdo explícito).
    YURI("Romance entre mulheres"),               // Romance afetivo entre mulheres (com conteúdo explícito)
    HAREM("Um protagonista, várias pretendentes"),// Um protagonista cercado por vários pretendentes amorosos.
    REVERSE_HAREM("Uma protagonista, vários pretendentes"), // Uma protagonista feminina cercada por vários pretendentes.
    SHONEN_AI("Romance leve entre homens"),       // Romance afetivo entre homens (sem conteúdo explícito).
    SHOUJO_AI("Romance leve entre mulheres"),     // Romance afetivo entre mulheres (sem conteúdo explícito).

    // Gêneros Narrativos e Ambientação
    CYBERPUNK("Futuro distópico e tecnologia"),    // Sociedade futurista com alta tecnologia e baixa qualidade de vida.
    PSYCHOLOGICAL("Foco no mental e emocional"),  // Focado no estado mental, traumas e jogos intelectuais.
    SUPERNATURAL("Elementos sobrenaturais"),      // Envolve elementos além da lógica humana (fantasmas, deuses).
    FANTASY("Um incrível mundo mágico"),        // Mundos medievais, magia e criaturas mitológicas.
    DARK_FANTASY("Mundo de fantasia sombrio"), // Fantasia com temas maduros, cenários pessimistas e elementos de horror.
    GORE("Violência e sangue explícito"),         // Violência extrema, cenas sangrentas e horror corporal.
    SUSPENSE("Tensão e antecipação"), // Focado em criar um clima de incerteza e expectativa nervosa.
    TERROR("Medo e atmosfera sombria"), // Focado no medo psicológico e no desconforto causado pelo desconhecido.
    HORROR("Choque e elementos assustadores"), // Focado em causar repulsa ou medo através de elementos visuais ou viscerais.
    GAKUEN("Ambientação escolar"),                // Histórias que se passam inteiramente no ambiente escolar.
    SPORTS("Competições esportivas"),             // Competições esportivas e superação através do exercício.
    POST_APOCALYPTIC("Mundo após o apocalipse"),  // Cenário após a destruição da civilização (sobrevivência).
    MYSTERY("Mistério e investigação"),           // Investigação, crimes e busca por respostas enigmáticas.
    ROMANCE("Foco em relacionamentos amorosos"),  // Focado primordialmente no desenvolvimento de relacionamentos amorosos.
    ADVENTURE("Jornada e exploração"),            // Focado em exploração, viagens e grandes jornadas.
    COMEDY("Humor e comédia"),                    // Conteúdo humorístico, sátiras ou situações engraçadas.
    SCI_FI("Ficção Científica");                  // Para temas de tecnologia, espaço, tempo ou ciência (SF).

    private String nomeFormatado;

    Categoria(String nomeFormatado) {
        this.nomeFormatado = nomeFormatado;
    }

    public String getNomeFormatado() {
        return nomeFormatado;
    }
}

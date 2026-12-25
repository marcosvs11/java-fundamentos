package simuladorluta.dominio;

public enum CategoriaLutador {
    CATEGORIA_INEXISTENTE(0, 50, "Inexistente"),
    CATEGORIA_LEVE(50, 76, "Leve"),
    CATEGORIA_MEDIO(76, 86, "Médio"),
    CATEGORIA_MEDIO_PESADO(86, 96, "Médio-Pesado"),
    CATEGORIA_PESADO(96, Integer.MAX_VALUE, "Pesado");

    private final int PESO_MINIMO;
    private final int PESO_MAXIMO;
    private final String CATEGORIA;

    CategoriaLutador(int PESO_MINIMO, int PESO_MAXIMO, String CATEGORIA) {
        this.PESO_MINIMO = PESO_MINIMO;
        this.PESO_MAXIMO = PESO_MAXIMO;
        this.CATEGORIA = CATEGORIA;
    }

    public static CategoriaLutador categoriaLutador (double peso) {
        for (CategoriaLutador categoriaLutador: values()) {
            if (peso >= categoriaLutador.getPESO_MINIMO() && peso < categoriaLutador.getPESO_MAXIMO()) {
                return categoriaLutador;
            }
        }
        return null;
    }

    public int getPESO_MINIMO() {
        return PESO_MINIMO;
    }

    public int getPESO_MAXIMO() {
        return PESO_MAXIMO;
    }

    public String getCATEGORIA() {
        return CATEGORIA;
    }
}

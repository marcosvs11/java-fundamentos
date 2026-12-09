package ex10.dominio;

public enum TipoCliente {
    PESSOA_FISICA(1, "Pessoa Física"),
    PESSOA_JURIDICA(2, "Pessoa Jurídica");

    public final int VALOR;
    public final String NOME_RELATORIO;

    public static TipoCliente tipoClientePorValor (int VALOR) {
        for (TipoCliente tipoCliente : values()) {
            if (tipoCliente.getVALOR() == VALOR)
                return tipoCliente;
        }
        return null;
    }

    TipoCliente(int VALOR, String NOME_RELATORIO) {
        this.VALOR = VALOR;
        this.NOME_RELATORIO = NOME_RELATORIO;

    }

    public int getVALOR() {
        return VALOR;
    }

    public String getNOME_RELATORIO() {
        return NOME_RELATORIO;
    }
}

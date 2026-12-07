package ex09.dominio;

public class Carro {
    private String nome;
    public static final int VELOCIDADE_LIMITE = 250;
    //  associa uma variável a um objeto e essa referência passa a ser imutável
    public final Comprador COMPRADOR = new Comprador();


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}

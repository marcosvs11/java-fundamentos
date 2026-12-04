package ex08.dominio;

public class Bolsista extends Aluno {
    private int bolsa;

    public Bolsista(String nome, int idade, char sexo, int matricula, String curso, int bolsa) {
        super(nome, idade, sexo, matricula, curso);
        this.bolsa = bolsa;
    }

    public void renovarBolsa() {
        System.out.println("Bolsa renovada por 6 meses");
    }

    @Override
    public void pagarMensalidade() {
        System.out.println("Mensalidade gratuita");
        emitirComprovante();
    }

    public void imprimeBolsista() {
        System.out.println("====BOLSISTA====");
        imprimeAluno();
        System.out.println("Bolsa: " + getBolsa());
    }

    public int getBolsa() {
        return bolsa;
    }

    public void setBolsa(int bolsa) {
        this.bolsa = bolsa;
    }
}

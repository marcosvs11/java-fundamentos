package ex08.test;

import ex08.dominio.Aluno;
import ex08.dominio.Bolsista;
import ex08.dominio.Pessoa;
import ex08.dominio.Visitante;

public class NavegacaoHerancaTest {
    public static void main(String[] args) {
        Visitante visitante1 = new Visitante("Giovanni", 17, 'F');
        Aluno aluno1 = new Aluno("Neymar", 16, 'M', 111, "Educação Física");
        Bolsista bolsista1 = new Bolsista("Marcos", 19, 'M', 1212, "Engenharia de Software", 700);

        bolsista1.imprimeBolsista();
        bolsista1.pagarMensalidade();

        aluno1.imprimeAluno();
        aluno1.pagarMensalidade();
    }
}

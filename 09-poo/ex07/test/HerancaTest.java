package ex07.test;

import ex07.dominio.Aluno;
import ex07.dominio.Funcionario;
import ex07.dominio.Pessoa;
import ex07.dominio.Professor;

public class HerancaTest {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Maracos", 19, 'M');
        Aluno aluno1 = new Aluno("Marcos", 19, 'M', 10, "Engenharia de Software");
        aluno1.imprime();
        Funcionario funcionario1 = new Funcionario("Mayla", 1, 'F', "Estoque", true);
        funcionario1.imprime();
        funcionario1.mudarTrabalho();
        funcionario1.imprime();
        Professor professor1 = new Professor("Clóvis de Barros", 68, 'M', "Filósofo", 4000.89);
        professor1.imprime();
        professor1.receberAumento(500.11);
        professor1.imprime();
    }
}


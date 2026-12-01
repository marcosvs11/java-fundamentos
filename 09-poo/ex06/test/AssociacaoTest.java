package ex06.test;

import ex06.dominio.Estudantes;
import ex06.dominio.Locais;
import ex06.dominio.Professores;
import ex06.dominio.Seminarios;

public class AssociacaoTest {
    public static void main(String[] args) {
        Locais local = new Locais("Rua maranguape");
        Estudantes estudante1 = new Estudantes("Marcos", 19);
        Estudantes estudante2 = new Estudantes("Mayla", 18);
        Professores professor = new Professores("Seedorf", "Injeção motivacional");
        Estudantes[] estudantesSeminario1 = {estudante1, estudante2};
        Seminarios seminario1 = new Seminarios("O Campeão Mudial 2012", estudantesSeminario1, local);
        Seminarios[] seminariosProfessor1 = {seminario1};
        professor.setSeminarios(seminariosProfessor1);
        estudante1.setSeminario(seminario1);
        professor.imprime();

    }
}

package ex12.test;

import ex12.repositorio.Repositorio;
import ex12.servico.RepositorioBancoDeDados;

public class RepositorioTest {
    static void main(String[] args) {
        Repositorio repositorio = new RepositorioBancoDeDados();
        repositorio.salvar();
    }
}

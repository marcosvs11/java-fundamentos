package simuladorluta.main;

import simuladorluta.dominio.Lutador;

import java.util.ArrayList;

public class Menu {
    public void mostrarMenu(ArrayList<Lutador> lutadores) {
        int i = 1;
        for (Lutador lutador : lutadores) {
            System.out.println(i + ": " + lutador.getNome() + " | Categoria " + lutador.getCategoria());
            i++;
        }
    }
    public void validarOpcaoMenu(int opcao, ArrayList<Lutador> lutadores) {
        if (opcao > lutadores.size() || opcao <= 0) {
            throw new IllegalArgumentException("Erro, opção inválida");

        }
    }
}

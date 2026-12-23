package simuladorluta.servico;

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

}

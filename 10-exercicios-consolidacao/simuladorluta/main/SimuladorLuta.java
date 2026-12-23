package simuladorluta.main;

import simuladorluta.dominio.Lutador;
import simuladorluta.servico.Luta;
import simuladorluta.servico.Menu;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public class SimuladorLuta {
    static void main(String[] args) {
        var teclado = new Scanner(System.in);
        ArrayList<Lutador> lutadores = new ArrayList<>();
        Luta luta = new Luta();
        Menu menu = new Menu();
        lutadores.add(new Lutador(
            "Pretty Boy", "França", 31, 1.75, 68.9, 11, 2, 1
        ));
        lutadores.add(new Lutador(
            "Putscript", "Brasil", 29, 1.68, 57.8, 14, 2, 3
        ));
        lutadores.add(new Lutador(
            "SnapShadow", "EUA", 35, 1.65, 80.9, 12,2,1
        ));
        lutadores.add(new Lutador(
            "DeadCode", "Austrália", 28, 1.93, 81.6, 13, 0, 2
        ));
        lutadores.add(new Lutador(
            "Ufcobol", "Brasil", 37, 1.70, 119.3, 5, 4, 3
        ));
        lutadores.add(new Lutador(
            "Nerdaad", "EUA", 30, 1.81, 105.7, 12, 2, 4
        ));
        System.out.println("==========================");
        System.out.println("        DESAFIANTE");
        System.out.println("==========================");
        menu.mostrarMenu(lutadores);
        System.out.print("Escolha o seu desafiante: ");
        int desafiante = teclado.nextInt();
        System.out.println("==========================");
        System.out.println("        DESAFIADO");
        System.out.println("==========================");
        menu.mostrarMenu(lutadores);
        System.out.print("Escolha o seu desafiado: ");
        int desafiado = teclado.nextInt();
        System.out.println("==========================");
        // luta.lutar(); -> não vai funcionar, pois nenhuma luta foi marcada
        luta.marcarLuta(lutadores.get(desafiante - 1), lutadores.get(desafiado - 1), 5);
        System.out.println("Luta marcada com sucesso!");
        System.out.println("Iniciando luta...");
        luta.lutar();
        if (luta.getVencedor() == null) {
            System.out.println("Esta luta não ganhador e sim um empate técnico!");
            return;
        }
        System.out.println("Vencedor: " + luta.getVencedor().getNome());
    }
}

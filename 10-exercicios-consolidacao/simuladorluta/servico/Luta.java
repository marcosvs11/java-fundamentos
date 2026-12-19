package simuladorluta.servico;

import simuladorluta.dominio.Lutador;

public class Luta {
    private Lutador desafiante;
    private Lutador desafiado;

    public void marcarLuta(Lutador desafiante, Lutador desafiado) {
        if (!desafiante.equals(desafiado)) {
            System.out.println("Erro, o desafiante e o desafiado são o mesmo lutador");
            return;
        }
        System.out.println("Abrakadraba");
    }

    public Lutador getDesafiante() {
        return desafiante;
    }

    public void setDesafiante(Lutador desafiante) {
        this.desafiante = desafiante;
    }

    public Lutador getDesafiado() {
        return desafiado;
    }

    public void setDesafiado(Lutador desafiado) {
        this.desafiado = desafiado;
    }
}

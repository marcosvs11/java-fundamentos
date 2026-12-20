package simuladorluta.servico;

import simuladorluta.dominio.Lutador;

import java.util.Random;

import static java.lang.Math.abs;

public class Luta {
    private Lutador desafiante;
    private Lutador desafiado;
    private Lutador vencedor;
    private int rounds;
    private boolean lutaMarcada = false;
    private boolean lutaRealizada = false;

    public void marcarLuta(Lutador desafiante, Lutador desafiado, int rounds) {
        if (desafiante.equals(desafiado) || !desafiante.getCategoria().equals(desafiado.getCategoria())) {
            System.out.println("Erro, o desafiante e o desafiado escolhidos não podem lutar um contra o outro");
            return;
        }
        if (rounds <= 0 || rounds > 5) {
            System.out.println("Erro, o número de rounds escolhido é inválido");
            return;
        }
        setDesafiante(desafiante);
        setDesafiado(desafiado);
        setRounds(rounds);
        setLutaMarcada(true);

    }
    public void lutar() {
        if (!lutaMarcada) {
            System.out.println("Erro, não foi encontrado uma luta foi marcada");
            return;
        }
        Random sorteio = new Random();
        int roundsRestante = rounds;
        int pontosDesafiante = 0;
        int pontosDesafiado = 0;
        int empate = 0;
        int diferencaPontos = 0;
        do {
            int resultadoNumerico = sorteio.nextInt(3);
            switch (resultadoNumerico) {
                case 0:
                    pontosDesafiante++;
                    desafiante.ganharLuta();
                    desafiado.perderLuta();
                case 1:
                    pontosDesafiado++;
                    desafiado.ganharLuta();
                    desafiante.perderLuta();
                case 2:
                    empate++;
                    desafiado.empatarLuta();
                    desafiante.empatarLuta();
            }
            diferencaPontos = abs(pontosDesafiante + pontosDesafiado);
            roundsRestante --;
        } while (diferencaPontos > roundsRestante || roundsRestante == 0);
        if (pontosDesafiante > pontosDesafiado) {
            vencedor = this.desafiante;
        } else if (pontosDesafiado > pontosDesafiante) {
            vencedor = this.desafiado;
        } else {
            vencedor = null;
        }
        setLutaRealizada(true);
    }

    public Lutador getDesafiante() {
        return desafiante;
    }

    private void setDesafiante(Lutador desafiante) {
        this.desafiante = desafiante;
    }

    public Lutador getDesafiado() {
        return desafiado;
    }

    private void setDesafiado(Lutador desafiado) {
        this.desafiado = desafiado;
    }

    public Lutador getVencedor() {
        return vencedor;
    }

    public void setVencedor(Lutador vencedor) {
        this.vencedor = vencedor;
    }

    public int getRounds() {
        return rounds;
    }

    private void setRounds(int rounds) {
        this.rounds = rounds;
    }

    public boolean isLutaMarcada() {
        return lutaMarcada;
    }

    private void setLutaMarcada(boolean lutaMarcada) {
        this.lutaMarcada = lutaMarcada;
    }

    public boolean isLutaRealizada() {
        return lutaRealizada;
    }

    private void setLutaRealizada(boolean lutaRealizada) {
        this.lutaRealizada = lutaRealizada;
    }
}

package simuladorluta.dominio;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static java.lang.Math.abs;

public class Luta {
    private Lutador desafiante;
    private Lutador desafiado;
    private String resultado;
    private int rounds;
    private boolean lutaMarcada = false;
    private boolean lutaRealizada = false;
    private List<String> historico = new ArrayList<>();

    public void marcarLuta(Lutador desafiante, Lutador desafiado, int rounds) {
        if (desafiante.equals(desafiado) || !desafiante.getCategoria().equals(desafiado.getCategoria())) {
            throw new IllegalArgumentException("Erro, o desafiante e o desafiado escolhidos não podem lutar um contra o outro");
        }
        if (rounds <= 0 || rounds > 5) {
            throw new IllegalArgumentException("Erro, o número de rounds escolhido é inválido");
        }
        if (desafiante.getCategoria().equals(CategoriaLutador.CATEGORIA_INEXISTENTE.getCATEGORIA()) || desafiado.getCategoria().equals(CategoriaLutador.CATEGORIA_INEXISTENTE.getCATEGORIA())) {
            throw new IllegalArgumentException("Erro, lutadores com a categoria \"Inexistente\" não podem marcar luta");
        }
        setDesafiante(desafiante);
        setDesafiado(desafiado);
        setRounds(rounds);
        setLutaMarcada(true);

    }
    public void lutar() {
        if (!lutaMarcada) {
            throw new IllegalArgumentException("Erro, não foi encontrado uma luta foi marcada");
        }
        if (lutaRealizada) {
            throw new IllegalArgumentException("Erro, essa luta já foi concluida");
        }
        if (desafiante.getCategoria().equals(CategoriaLutador.CATEGORIA_INEXISTENTE.getCATEGORIA()) || desafiado.getCategoria().equals(CategoriaLutador.CATEGORIA_INEXISTENTE.getCATEGORIA())) {
            throw new IllegalArgumentException("Erro, lutadores com a categoria \"Inexistente\" não podem lutar");
        }
        Random sorteio = new Random();
        int roundAtual = 1;
        int roundsRestante = rounds;
        int pontosDesafiante = 0;
        int pontosDesafiado = 0;
        int empate = 0;
        int diferencaPontos = 0;
        String lutadorRoundVencedor = "";
        do {
            int resultadoNumerico = sorteio.nextInt(3);
            switch (resultadoNumerico) {
                case 0:
                    pontosDesafiante++;
                    lutadorRoundVencedor = getDesafiante().getNome();
                    break;
                case 1:
                    pontosDesafiado++;
                    lutadorRoundVencedor = getDesafiado().getNome();
                    break;
                case 2:
                    empate++;
                    lutadorRoundVencedor = "Empate";
                    break;
            }
            diferencaPontos = abs(pontosDesafiante - pontosDesafiado);
            roundsRestante --;
            historico.add("Round " + roundAtual + " -> Resultado Parcial: " + lutadorRoundVencedor);
            roundAtual++;
            if (roundsRestante == 0) {
                break;
            }
        } while (diferencaPontos <= roundsRestante);
        if (pontosDesafiante > pontosDesafiado) {
            setResultado(this.desafiante.getNome() + " (CAMPEÃO)");
            desafiante.ganharLuta();
            desafiado.perderLuta();
        } else if (pontosDesafiado > pontosDesafiante) {
            setResultado(this.desafiado.getNome() + " (CAMPEÃO)");
            desafiado.ganharLuta();
            desafiante.perderLuta();
        } else {
            resultado = "Empate";
            desafiante.empatarLuta();
            desafiado.empatarLuta();
        }
        historico.add("Placar -> " + pontosDesafiante + " x " + pontosDesafiado + "\nResultado Final: " + getResultado());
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

    public String getResultado() {
        return resultado;
    }

    private void setResultado(String resultado) {
        this.resultado = resultado;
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

    public List<String> getHistorico() {
        return List.copyOf(historico);
    }

    private void setHistorico(List<String> historico) {
        this.historico = historico;
    }
}


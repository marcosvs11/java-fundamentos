package simuladorluta.dominio;

public class Lutador {
    private String nome;
    private String nacionalidade;
    private int idade;
    private double altura;
    private double peso;
    private String categoria;
    private int vitorias;
    private int derrotas;
    private int empates;

    public Lutador(String nome, String nacionalidade, int idade, double altura, double peso, int vitorias, int derrotas, int empates) {
        setNome(nome);
        setNacionalidade(nacionalidade);
        setIdade(idade);
        setAltura(altura);
        setPeso(peso);
        setVitorias(vitorias);
        setDerrotas(derrotas);
        setEmpates(empates);
    }

    @Override
    public String toString() {
        return "Lutador {" +
            "nome='" + nome + '\'' +
            ", nacionalidade='" + nacionalidade + '\'' +
            ", idade=" + idade + " anos" +
            ", altura=" + altura + " metros" +
            ", peso=" + peso + "kg" +
            ", categoria='" + categoria + '\'' +
            ", vitorias=" + vitorias +
            ", derrotas=" + derrotas +
            ", empates=" + empates +
            '}';
    }

    public void ganharLuta() {
        setVitorias(this.vitorias + 1);
    }
    public void empatarLuta() {
        setEmpates(this.empates + 1);
    }
    public void perderLuta() {
        setDerrotas(this.derrotas + 1);
    }

    public String getNome() {
        return nome;
    }

    private void setNome(String nome) {
        this.nome = nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    private void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public int getIdade() {
        return idade;
    }

    private void setIdade(int idade) {
        if (idade <= 0) {
            throw new IllegalArgumentException("O peso deve ser maior que 0");
        }
        if (idade < 18) {
            throw new IllegalArgumentException("O lutador precisa ser maior de idade");
        }
        this.idade = idade;
    }

    public double getAltura() {
        return altura;
    }

    private void setAltura(double altura) {
        if (altura <= 0) {
            throw new IllegalArgumentException("A altura deve ser maior que 0");
        }
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    private void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("O peso deve ser maior que 0");
        }
        if (peso < 50 || peso > 120) {
            setCategoria("Sem classificação");
        } else if (peso <= 70) {
            setCategoria("Leve");
        } else if (peso <= 85) {
            setCategoria("Médio");
        } else if (peso <= 95) {
            setCategoria("Médio-Pesado");
        } else if (peso <= 120) {
            setCategoria("Pesado");
        }
            this.peso = peso;
    }

    public String getCategoria() {
        return categoria;
    }

    private void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getVitorias() {
        return vitorias;
    }

    private void setVitorias(int vitorias) {
        this.vitorias = vitorias;
    }

    public int getDerrotas() {
        return derrotas;
    }

    private void setDerrotas(int derrotas) {
        this.derrotas = derrotas;
    }

    public int getEmpates() {
        return empates;
    }

    private void setEmpates(int empates) {
        this.empates = empates;
    }
}

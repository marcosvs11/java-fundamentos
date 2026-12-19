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
    private CategoriaLutador categoriaLutador;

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
        if (nome.isBlank()) {
            throw new IllegalArgumentException("Digite um nome válido");
        }
        this.nome = nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    private void setNacionalidade(String nacionalidade) {
        if (nacionalidade.isBlank()) {
            throw new IllegalArgumentException("Digite uma nacionalidade válida");
        }
        this.nacionalidade = nacionalidade;
    }

    public int getIdade() {
        return idade;
    }

    private void setIdade(int idade) {
        if (idade <= 0) {
            throw new IllegalArgumentException("A idade deve ser maior que 0");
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
        // acessa classe enum com o parametro sendo o peso do lutador e dessa forma retorna a categoria adequada para ele
        setCategoria(CategoriaLutador.categoriaLutador(peso).getCATEGORIA());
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
        if (vitorias < 0) {
            throw new IllegalArgumentException("O número de vitórias não pode ser menor que 0");
        }
        this.vitorias = vitorias;
    }

    public int getDerrotas() {
        return derrotas;
    }

    private void setDerrotas(int derrotas) {
        if (derrotas < 0) {
            throw new IllegalArgumentException("O número de derrotas não pode ser menor que 0");
        }
        this.derrotas = derrotas;
    }

    public int getEmpates() {
        return empates;
    }

    private void setEmpates(int empates) {
        if (empates < 0) {
            throw new IllegalArgumentException("O número de empates não pode ser menor que 0");
        }
        this.empates = empates;
    }

    private CategoriaLutador getCategoriaLutador() {
        return categoriaLutador;
    }

    private void setCategoriaLutador(CategoriaLutador categoriaLutador) {
        this.categoriaLutador = categoriaLutador;
    }
}

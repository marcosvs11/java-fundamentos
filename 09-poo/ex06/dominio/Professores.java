package ex06.dominio;

public class Professores {
    private String nome;
    private String especialidade;
    private Seminarios[] seminarios;


    public Professores(String nome, String especialidade) {
        this.nome = nome;
        this.especialidade = especialidade;
    }

    public Professores(String nome, String especialidade, Seminarios[] seminarios) {
        this.nome = nome;
        this.especialidade = especialidade;
        this.seminarios = seminarios;
    }

    public void imprime() {
        System.out.println("========================");
        System.out.println("  REGISTRO SEMINÁRIOS");
        System.out.println("========================");
        System.out.println("Professor: " + this.nome);
        if (this.seminarios == null) return;
        for (Seminarios seminario : this.seminarios) {
            System.out.println("Título: " + seminario.getTitulo());
            System.out.println("Endereço: " + seminario.getLocal().getEndereco());
            if (seminario.getEstudantes() == null || seminario.getEstudantes().length == 0) continue;
            System.out.print("Estudantes: ");
            int i = 0;
            for (Estudantes estudante: seminario.getEstudantes()) {
                if (i == seminario.getEstudantes().length - 1) {
                    System.out.println(estudante.getNome() + " -> " + estudante.getIdade() + " anos");
                } else {
                    System.out.print(estudante.getNome() + " -> " + estudante.getIdade() + " anos" + ", ");
                }
                i++;
            }

        }
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setSeminarios(Seminarios[] seminarios) {
        this.seminarios = seminarios;
    }

    public Seminarios[] getSeminarios() {
        return seminarios;
    }
}

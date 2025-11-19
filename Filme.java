public class Filme {
    private String nome;
    private String diretor;
    private String descricao;
    private String genero;
    private String duracao;

    // Constructor
    public Filme(String nome, String diretor, String descricao, String genero, String duracao) {
        this.nome = nome;
        this.diretor = diretor;
        this.descricao = descricao;
        this.genero = genero;
        this.duracao = duracao;
    }

    // Getters
    public String getNome() { return nome; }
    public String getDiretor() { return diretor; }
    public String getDescricao() { return descricao; }

    // toString para facilitar a impressão no menu 
    @Override
    public String toString() {
        return nome + " (" + duracao + ") - " + genero;
    }
}
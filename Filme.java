public class Filme {
    private String nome;
    private String diretor;
    private String descricao;
    private String genero;
    private String duracao;
    private boolean em3D;

    // Constructor adicionado boolean em3D
    public Filme(String nome, String diretor, String descricao, String genero, String duracao, boolean em3D) {
        this.nome = nome;
        this.diretor = diretor;
        this.descricao = descricao;
        this.genero = genero;
        this.duracao = duracao;
        this.em3D = em3D;
    }

    // Getters
    public String getNome() { return nome; }
    public String getDiretor() { return diretor; }
    public String getDescricao() { return descricao; }
    public String getGenero() { return genero; }
    public String getDuracao() { return duracao; }
    public boolean is3D() { return em3D; }

    // toString para facilitar a impressão no menu e mostrar se é 3D 
    @Override
    public String toString() {
        String etiqueta3D = em3D ? " [3D]" : "";
        return nome + etiqueta3D + " (" + duracao + ") - " + genero;
    }
}
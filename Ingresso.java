public class Ingresso {
    protected Filme filme;
    protected String horarioSessao;
    protected int qtdInteira;
    protected int qtdMeia;
    
    // Constantes de preço encapsuladas
    protected double PRECO_INTEIRA = 24.00;
    protected double PRECO_MEIA = 12.00;

    public Ingresso(Filme filme, String horarioSessao, int qtdInteira, int qtdMeia) {
        this.filme = filme;
        this.horarioSessao = horarioSessao;
        this.qtdInteira = qtdInteira;
        this.qtdMeia = qtdMeia;
    }
    // Método para polimorfimos
    public void acessoLanchonete() {
        System.out.println("Compre um ingresso VIP para acessar a lanchonete.");
    }

    // Calcular o total seguindo a regra de negócio
    public double getValorTotal() {
        return (qtdInteira * PRECO_INTEIRA) + (qtdMeia * PRECO_MEIA);
    }

    // Formatação do resumo da compra
    public void imprimirResumo() {
        System.out.println("\n--- RESUMO DA COMPRA ---");
        System.out.println("Filme: " + filme.getNome());
        System.out.println("Diretor: " + filme.getDiretor());
        System.out.println("Sessão: " + horarioSessao);
        System.out.println("Ingressos: " + qtdInteira + " Inteira(s) e " + qtdMeia + " Meia(s)");
        System.out.printf("Total a pagar: R$ %.2f\n", getValorTotal());
        acessoLanchonete();
        System.out.println("--------------------------");
    }
}
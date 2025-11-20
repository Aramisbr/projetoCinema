public class IngressoVIP extends Ingresso {

    public IngressoVIP(Filme filme, String horarioSessao, int qtdInteira, int qtdMeia) {
        // Chama o construtor da classe ingresso
        super(filme, horarioSessao, qtdInteira, qtdMeia);
        
        // Preço do VIP é o dobro
        this.PRECO_INTEIRA = 48.00;
        this.PRECO_MEIA = 24.00;
    }
    // Polimorfismo
    @Override
    public void acessoLanchonete() {
        System.out.println("Lanchonete do cinema liberada!");
    }
}
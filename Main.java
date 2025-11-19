public class Main {
    public static void main(String[] args) {
        // Instancia o controlador
        MenuController menu = new MenuController();

        System.out.println("--- BEM-VINDO AO CINEMA JAVA ---");

        // Fluxo principal usando os métodos do objeto menu
        Filme filmeSelecionado = menu.selecionarFilme();
        
        // Cria o objeto ingresso com os dados coletados
        Ingresso novoIngresso = menu.coletarDadosCompra(filmeSelecionado);
        
        // Exibe o resultado
        novoIngresso.imprimirResumo();

        menu.fecharScanner();
    }
}
import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

public class MenuController {
    
    private ArrayList<Filme> listaFilmes;
    private Scanner scanner;

    public MenuController() {
        this.scanner = new Scanner(System.in);
        this.listaFilmes = new ArrayList<>();
        inicializarFilmes(); // Popula a lista ao criar o controller
    }

    // Método auxiliar para criar a lista pré-definida
    private void inicializarFilmes() {
        listaFilmes.add(new Filme("Duna: Parte 2", "Denis Villeneuve", "Épico sci-fi", "Ficção Científica", "2h 46m", true)); // 3D
        listaFilmes.add(new Filme("O Dublê", "David Leitch", "Ação e comédia", "Ação", "2h 06m", false));
        listaFilmes.add(new Filme("Guerra Civil", "Alex Garland", "Distopia americana", "Ação/Suspense", "1h 49m", false));
        listaFilmes.add(new Filme("Godzilla e Kong", "Adam Wingard", "Monstros gigantes", "Ação", "1h 55m", true)); // 3D
    }

    // Função para selecionar filme
    public Filme selecionarFilme() {
        int escolha = 0;
        
        System.out.println("--- FILMES EM CARTAZ ---");
        for (int i = 0; i < listaFilmes.size(); i++) {
            System.out.println((i + 1) + ". " + listaFilmes.get(i));
        }

        do {
            System.out.print("\nEscolha o número do filme: ");
            try {
                escolha = scanner.nextInt();
                if (escolha < 1 || escolha > listaFilmes.size()) {
                    System.out.println("Opção inválida.");
                    escolha = 0;
                }
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números.");
                scanner.next();
            }
        } while (escolha == 0);

        scanner.nextLine();
        return listaFilmes.get(escolha - 1);
    }

    // Função para comprar ingresso
    public Ingresso coletarDadosCompra(Filme filmeEscolhido) {
        System.out.print("Digite a sessão (ex: 18:30): ");
        String sessao = scanner.nextLine();

        // Pergunta o tipo de ingresso
        System.out.println("Tipo de Ingresso: [1] Comum | [2] VIP");
        int tipo = scanner.nextInt();

        // Validação do 3D
        if (tipo == 1 && filmeEscolhido.is3D()) {
            System.out.println("ERRO: Filmes 3D só podem ser assistidos com Ingresso VIP!");
            // Recursividade: Chama o método de novo para ele tentar outra vez
            return coletarDadosCompra(filmeEscolhido);
        }

        int inteiras = lerQuantidade("Inteira");
        int meias = lerQuantidade("Meia");

        // Retorna o objeto baseado na escolha
        if (tipo == 2) {
            return new IngressoVIP(filmeEscolhido, sessao, inteiras, meias);
        } else {
            return new Ingresso(filmeEscolhido, sessao, inteiras, meias);
        }
    }

    // Método para evitar repetição de código na leitura de inteiros
    private int lerQuantidade(String tipo) {
        int qtd = -1;
        do {
            System.out.print("Quantidade de " + tipo + ": ");
            try {
                qtd = scanner.nextInt();
                if (qtd < 0) {
                    System.out.println("Não pode ser negativo.");
                    qtd = -1;
                }
            } catch (InputMismatchException e) {
                System.out.println("Digite um número válido.");
                scanner.next();
            }
        } while (qtd == -1);
        return qtd;
    }

    public void fecharScanner() {
        scanner.close();
    }
}
package biblioteca;

public class Biblioteca {

    private final ItemBiblioteca[] acervo;
    private int quantidadeItens;

    public Biblioteca(int capacidade) {
        this.acervo = new ItemBiblioteca[capacidade];
        this.quantidadeItens = 0;
    }

    public boolean cadastrarItem(ItemBiblioteca item) {
        if (quantidadeItens >= acervo.length) {
            System.out.printf("Acervo cheio. Nao foi possivel cadastrar: %s%n", item.getTitulo());
            return false;
        }
        acervo[quantidadeItens] = item;
        quantidadeItens++;
        return true;
    }

    public boolean emprestar(ItemBiblioteca item, Usuario usuario) {
        if (!item.isDisponivel()) {
            System.out.printf("Emprestimo recusado: '%s' nao esta disponivel.%n", item.getTitulo());
            return false;
        }
        if (!usuario.podeEmprestar()) {
            System.out.printf("Emprestimo recusado: %s ja atingiu o limite de %d itens.%n", 
                usuario.getNome(), usuario.getLimiteItens());
            return false;
        }

        item.emprestar();
        usuario.registrarEmprestimo();
        System.out.printf("Emprestimo OK: '%s' para %s%n", item.getTitulo(), usuario.getNome());
        return true;
    }

    public boolean devolver(ItemBiblioteca item, Usuario usuario) {
        if (item.isDisponivel()) {
            System.out.printf("Devolucao invalida: '%s' nao estava emprestado.%n", item.getTitulo());
            return false;
        }

        item.devolver();
        usuario.registrarDevolucao();
        System.out.printf("Devolucao OK: '%s' por %s%n", item.getTitulo(), usuario.getNome());
        return true;
    }

    public void listarAcervo() {
        System.out.printf("----- ACERVO DA BIBLIOTECA -----%n");
        for (int i = 0; i < quantidadeItens; i++) {
            System.out.printf("%s%n", acervo[i]);
        }
        System.out.printf("---------------------------------%n");
    }
}
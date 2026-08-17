package biblioteca;

public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca(10);

        Livro domCasmurro = new Livro("L001", "Dom Casmurro", "Machado de Assis");
        Livro oCortico = new Livro("L002", "O Cortico", "Aluisio Azevedo");
        Livro capitaesDaAreia = new Livro("L003", "Capitaes da Areia", "Jorge Amado");
        Revista superInteressante = new Revista("R001", "Superinteressante", 245);
        Revista natGeo = new Revista("R002", "National Geographic Brasil", 312);

        biblioteca.cadastrarItem(domCasmurro);
        biblioteca.cadastrarItem(oCortico);
        biblioteca.cadastrarItem(capitaesDaAreia);
        biblioteca.cadastrarItem(superInteressante);
        biblioteca.cadastrarItem(natGeo);

        biblioteca.listarAcervo();

        Aluno joao = new Aluno("Joao");
        Professor maria = new Professor("Maria");

        System.out.printf("%n");
        System.out.printf("=== Cenario de teste: emprestimos ===%n");

        biblioteca.emprestar(domCasmurro, joao);
        biblioteca.emprestar(oCortico, joao);
        biblioteca.emprestar(superInteressante, joao);

        biblioteca.emprestar(capitaesDaAreia, joao);

        biblioteca.emprestar(natGeo, maria);

        System.out.printf("%n");
        biblioteca.listarAcervo();

        System.out.printf("%n");
        System.out.printf("%s%n", joao);
        System.out.printf("%s%n", maria);

        System.out.printf("%n");
        System.out.printf("=== Extensibilidade: nova categoria DVD, zero alteracoes no resto do codigo ===%n");
        DVD cidadeDeDeus = new DVD("D001", "Cidade de Deus", 130);
        biblioteca.cadastrarItem(cidadeDeDeus);
        biblioteca.emprestar(cidadeDeDeus, maria);
        biblioteca.listarAcervo();
    }
}
package biblioteca;

public abstract class Usuario {

    private final String nome;
    private int quantidadeEmprestada;

    protected Usuario(String nome) {
        this.nome = nome;
        this.quantidadeEmprestada = 0;
    }

    public abstract int getLimiteItens();

    public String getNome() {return nome;}

    public int getQuantidadeEmprestada() {return quantidadeEmprestada;}

    public boolean podeEmprestar() {return quantidadeEmprestada < getLimiteItens();}

    void registrarEmprestimo() {quantidadeEmprestada++;}

    void registrarDevolucao() {
        if (quantidadeEmprestada > 0) {
            quantidadeEmprestada--;
        }
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - %d/%d itens emprestados",
            nome, getClass().getSimpleName(), quantidadeEmprestada, getLimiteItens());
    }
}
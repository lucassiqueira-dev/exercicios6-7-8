package biblioteca;

public class Livro extends ItemBiblioteca {

    private static final int PRAZO_DIAS = 14;
    private static final double MULTA_POR_DIA = 0.50;

    private final String autor;

    public Livro(String codigo, String titulo, String autor) {
        super(codigo, titulo);
        this.autor = autor;
    }

    public String getAutor() {return autor;}

    @Override
    public int getPrazoEmprestimoDias() {
        return PRAZO_DIAS;
    }

    @Override
    public double getMultaPorDia() {
        return MULTA_POR_DIA;
    }
}
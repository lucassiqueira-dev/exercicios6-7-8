package biblioteca;

public class Revista extends ItemBiblioteca {

    private static final int PRAZO_DIAS = 7;
    private static final double MULTA_POR_DIA = 1.00;

    private final int edicao;

    public Revista(String codigo, String titulo, int edicao) {
        super(codigo, titulo);
        this.edicao = edicao;
    }

    public int getEdicao() {return edicao;}

    @Override
    public int getPrazoEmprestimoDias() {
        return PRAZO_DIAS;
    }

    @Override
    public double getMultaPorDia() {
        return MULTA_POR_DIA;
    }
}
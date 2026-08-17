package biblioteca;

public class DVD extends ItemBiblioteca {

    private static final int PRAZO_DIAS = 5;
    private static final double MULTA_POR_DIA = 2.00;

    private final int duracaoMinutos;

    public DVD(String codigo, String titulo, int duracaoMinutos) {
        super(codigo, titulo);
        this.duracaoMinutos = duracaoMinutos;
    }

    public int getDuracaoMinutos() {return duracaoMinutos;}

    @Override
    public int getPrazoEmprestimoDias() {
        return PRAZO_DIAS;
    }

    @Override
    public double getMultaPorDia() {
        return MULTA_POR_DIA;
    }
}
package biblioteca;

public abstract class ItemBiblioteca {
	private final String codigo;
	private final String titulo;
	private boolean disponivel;
	
	protected ItemBiblioteca(String codigo, String titulo) {
		this.codigo = codigo;
		this.titulo = titulo;
		this.disponivel = true;
	}
	
	public abstract int getPrazoEmprestimoDias();
	public abstract double getMultaPorDia();
	
	public String getCodigo() { return codigo;}
	
	public String getTitulo() { return titulo;}
	
	public boolean isDisponivel() { return disponivel;}
	
	void emprestar() {
		if(!disponivel) {
			throw new IllegalStateException(String.format("Item '%s' já está emprestado.", titulo));
		}
		disponivel = false;
	}
	
	void devolver() {disponivel = true;}
	
	@Override
	public String toString() {
		return String.format(
			"[%s] %-28s (%-8s) | %-11s | prazo: %2d dias | multa: R$ %.2f/dia",
			codigo,
			titulo,
			getClass().getSimpleName(),
			disponivel ? "DISPONIVEL" : "EMPRESTADO",
			getPrazoEmprestimoDias(),
			getMultaPorDia()
		);
	}
}
public class Xpto extends Empregado {
		
	public Xpto(int codigo, String nome, double salarioDia, int numeroDiasTrabalho) {
		super(codigo, nome, salarioDia, numeroDiasTrabalho);
	}
	
	public double calcularSalario() {
		return getNumeroDiasTrabalho() * getSalarioDia();
	}
	
	
	public String toString() {
		return String.format("codigo: %d, nome: %s, salarioDia: %f, numeroDiasTrabalho: %d",
			getCodigo(), getNome(), getSalarioDia(), getNumeroDiasTrabalho());
	}
	
}
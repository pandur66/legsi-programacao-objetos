public class Gestor extends Empregado {
	private double taxaPremioGestao;
	
	public Gestor(int codigo, String nome, double salarioDia, int numeroDiasTrabalho, double taxaPremioGestao) {
		super(codigo, nome, salarioDia, numeroDiasTrabalho);
		this.taxaPremioGestao = taxaPremioGestao;
	}
	
	public double getTaxaPremioGestao() {
		return taxaPremioGestao;
	}
	
	public void setTaxaPremioGestao(double taxaPremioGestao) {
		this.taxaPremioGestao = taxaPremioGestao;		
	}
	
	public double calcularSalario() {
		return getNumeroDiasTrabalho() * getSalarioDia() * (1 + taxaPremioGestao);
	}
	
	public String toString() {
		return String.format("codigo: %d, nome: %s, salarioDia: %f, numeroDiasTrabalho: %d, taxaPremioGestao: %f",
			getCodigo(), getNome(), getSalarioDia(), getNumeroDiasTrabalho(), getTaxaPremioGestao());
	}
}
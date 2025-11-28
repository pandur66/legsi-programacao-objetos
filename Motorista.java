public class Motorista extends Empregado {
	private double numeroKmPercorridos;
	
	private static double precoKM;
	
	public Motorista(int codigo, String nome, double salarioDia, int numeroDiasTrabalho, double numeroKmPercorridos) {
		super(codigo, nome, salarioDia, numeroDiasTrabalho);
		this.numeroKmPercorridos = numeroKmPercorridos;
	}
	
	public double getNumeroKmPercorridos() {
		return numeroKmPercorridos;
	}
	
	public void setNumeroKmPercorridos(double numeroKmPercorridos)
	{
		this.numeroKmPercorridos = numeroKmPercorridos;
	}
	
	public static double getPrecoKm() {
		return precoKM;
	}
	
	public static void setPrecoKm(double precoKM) {
		Motorista.precoKM = precoKM;
	}
	
	public double calcularSalario() {
		return getNumeroDiasTrabalho() * getSalarioDia() + (numeroKmPercorridos * precoKM);
	}
	
	public String toString() {
		return String.format("codigo: %d, nome: %s, salarioDia: %f, numeroDiasTrabalho: %d, numeroKmPercorridos: %f",
			getCodigo(), getNome(), getSalarioDia(), getNumeroDiasTrabalho(), getNumeroKmPercorridos());
	}
	
}
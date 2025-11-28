public abstract class Empregado {
	private int codigo;
	private String nome;
	private double salarioDia;
	private int numeroDiasTrabalho;

	
	public Empregado(int codigo, String nome, double salarioDia, int numeroDiasTrabalho) {
		this.codigo = codigo;
		this.nome = nome;
		this.salarioDia = salarioDia;
		this.numeroDiasTrabalho = numeroDiasTrabalho;
	}
	
	public int getCodigo() {
		return codigo;
	}
	
	public String getNome() {
		return nome;
	}
	
	public double getSalarioDia() {
		return salarioDia;
	}
	
	public int getNumeroDiasTrabalho() {
		return numeroDiasTrabalho;
	}
	
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public void setSalarioDia(double salarioDia) {
		this.salarioDia = salarioDia;
	}
	
	public void setNumeroDiasTrabalho(int numeroDiasTrabalho) {
		this.numeroDiasTrabalho = numeroDiasTrabalho;
	}
	
	public abstract double calcularSalario();
		

	

}
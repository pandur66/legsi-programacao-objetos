public class Cartao {
	private double totalCompras;
	private int totalPontos;
	private String codigo;
	private String nome;
	private double taxaPremio;
	
	public Cartao() {
	}
	
	public Cartao(String novoCodigo, String novoNome) {
		codigo = novoCodigo;
		nome = novoNome; 
	}
	
	public Cartao(String novoCodigo, String novoNome, double novaTaxaPremio) {
		codigo = novoCodigo;
		nome = novoNome; 
		taxaPremio = novaTaxaPremio;
	}
	
	public double getTotalCompras() {
		return totalCompras;
	}
	
	public int getTotalPontos() {
		return totalPontos;
	}
	
	public String getCodigo() {
		return codigo;
	}
	
	public String getNome() {
		return nome;
	}
	
	public double getTaxaPremio() {
		return taxaPremio;
	}
	
	public void setCodigo(String novoCodigo) {
		codigo = novoCodigo;
	}
	
	public void setNome(String novoNome) {
		nome = novoNome;
	}
	
	public void setTaxaPremio(double novaTaxaPremio) {
		taxaPremio = novaTaxaPremio;
	}
	
	public void registarCompra(double valorCompra) {
		if (valorCompra > 0) {
			totalCompras += valorCompra;
			int pontosGanhos = (int) (valorCompra * taxaPremio);
			totalPontos += pontosGanhos;
		} else {
			System.out.println("Introduziu um valor < 1: " + valorCompra);
		}
	}
		
	public void descontarPontos(int pontosDescontar) {
		if (totalPontos >= pontosDescontar) {
			totalPontos -= pontosDescontar;
		} else {
			System.out.println("Pontos insuficientes, pretende descontar " 
			+ pontosDescontar 
			+ " quando só tem " + totalPontos + " pontos.");
		}
	}
	
	public void descarregarPontos(Cartao cartaoDoador, int pontos) {
		if (pontos <= 0) {
			System.out.println("Pontos deverá ser um numero > 0");
		} else if (cartaoDoador.totalPontos >= pontos) {
			totalPontos += pontos;
			cartaoDoador.totalPontos -= pontos;
		} else {
			System.out.printf("Pontos insuficientes, o cartao apenas tem %d\n", pontos);
		}			
	}
	
	public Cartao copiarCartao() {
		Cartao novoCartao = new Cartao();
		novoCartao.totalCompras = totalCompras;
		novoCartao.totalPontos = totalPontos;
		novoCartao.codigo = codigo;
		novoCartao.nome = nome;
		novoCartao.taxaPremio = taxaPremio;
		return novoCartao;
	}
	
	public String toString() {
		return "codigo: " + codigo
			+ " nome: " + nome
			+ " taxa premio: " + taxaPremio
			+ " total compras: " + totalCompras
			+ " total pontos: " + totalPontos;
	}
}
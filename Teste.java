public class Teste {
	public static void main(String[] args) {
		Cartao c = new Cartao("C001", "Cliente 1", 1);
		//c.setCodigo("C001");
		//c.setNome("Cliente 1");
		//c.setTaxaPremio(1);
	/*
		System.out.println("codigo cartao: " + c.getCodigo());
		System.out.println("nome " + c.getNome());
		System.out.println("total compras " + c.getTotalCompras());
		System.out.println("total pontos " + c.getTotalPontos()); */
		
		System.out.println(c);
		Cartao c2 = c.copiarCartao();
		c2.setCodigo("C002");
		c2.setNome("Cliente2");
		System.out.println(c);
		System.out.println(c2);
		
		

		/*
		c.registarCompra(100);
		
		System.out.println("totais apos compra 100 euros");
		System.out.println("total compras " + c.getTotalCompras());
		System.out.println("total pontos " + c.getTotalPontos());
		
		c.descontarPontos(50);
		
		System.out.println("totais apos de descontar 50 euros");
		System.out.println("total compras " + c.getTotalCompras());
		System.out.println("total pontos " + c.getTotalPontos());
		
		System.out.println(c.toString()); */
		
	}
}
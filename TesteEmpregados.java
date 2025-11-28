public class TesteEmpregados {
	public static void main(String[] args) {
		Motorista m1 = new Motorista(1, "Motorista1", 22, 100, 1023);
		/*m1.setCodigo(1);
		m1.setNome("Motorista1");
		m1.setNumeroDiasTrabalho(22);
		m1.setSalarioDia(100);
		m1.setNumeroKmPercorridos(1023);*/
		
		System.out.printf("codigo: %d, nome: %s, numDiasTrabalho: %d, salarioDia: %f, kmPercorridos: %f\n",
			m1.getCodigo(), m1.getNome(), m1.getNumeroDiasTrabalho(), m1.getSalarioDia(), m1.getNumeroKmPercorridos());
		
		System.out.printf("salario m1: %f\n", m1.calcularSalario());
		
		Motorista.setPrecoKm(0.1);
		
		Motorista m2 = new Motorista(2, "Motorista2", 22, 100, 110);
		/*m2.setCodigo(2);
		m2.setNome("Motorista2");
		m2.setNumeroDiasTrabalho(22);
		m2.setSalarioDia(100);
		m2.setNumeroKmPercorridos(110);*/
		
		System.out.printf("codigo: %d, nome: %s, numDiasTrabalho: %d, salarioDia: %f, kmPercorridos: %f\n",
			m2.getCodigo(), m2.getNome(), m2.getNumeroDiasTrabalho(), m2.getSalarioDia(),  m2.getNumeroKmPercorridos());
			
		System.out.printf("salario m2: %f\n", m2.calcularSalario());
		
		//Gestor g1 = new Gestor();
		ListaEmpregados lista = new ListaEmpregados(10);
		lista.inserir(m1);
		lista.inserir(m2);
		lista.inserir(new Gestor(3, "Gestor 1", 22, 100, 1));
		lista.inserir(new Xpto(4, "Xpto 1", 22, 100));
		
		System.out.printf("Total salários: %f\n", lista.calcularTotalSalario());
		System.out.printf("Total km percorridos: %f\n", lista.calcularTotalKmPercorridos());
		System.out.printf("Total Gestores: %d\n", lista.calcularTotalGestores());
		System.out.printf("Total por tipo (Gestor): %d\n", 
			lista.calcularTotalEmpregadosPorTipo("Gestor"));
		System.out.printf("Total por tipo (Motorista): %d\n", 
			lista.calcularTotalEmpregadosPorTipo("Motorista"));
		System.out.printf("Total por tipo (xpto): %d\n", 
			lista.calcularTotalEmpregadosPorTipo("xpto"));
		System.out.printf("Verificar existe(1): %b\n", 
			lista.verificarExiste(1));
		System.out.printf("Verificar existe(2): %b\n", 
			lista.verificarExiste(2));
		System.out.printf("Verificar existe(3): %b\n", 
			lista.verificarExiste(3));
		System.out.printf("Verificar existe(4): %b\n", 
			lista.verificarExiste(4));
		System.out.printf("Verificar existe(5): %b\n", 
			lista.verificarExiste(5));
		System.out.printf("Obter por codigo(1): %s\n", lista.obterPorCodigo(1));
		System.out.printf("Obter por codigo(2): %s\n", lista.obterPorCodigo(2));
		System.out.printf("Obter por codigo(4): %s\n", lista.obterPorCodigo(4));
	}
}
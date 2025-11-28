public class ListaEmpregados {
	private Empregado[] lista;
	private int tamanho;

	public ListaEmpregados(int capacidade) {
		lista = new Empregado[capacidade];
	}
	
	public void inserir(Empregado empregado) {
		if (tamanho < lista.length) {
			lista[tamanho] = empregado;
			tamanho++;
		}
	}
	
	public double calcularTotalSalario() {
		double total = 0;
		for (int i=0; i<tamanho; i++) {
			Empregado e = lista[i];
			total += e.calcularSalario();
		}
		return total;
	}
	
	public double calcularTotalKmPercorridos() {
		double total = 0;
		for (int i=0; i<tamanho; i++) {
			Empregado e = lista[i];
			if (e instanceof Motorista) {
				total += ((Motorista) e).getNumeroKmPercorridos();
			}
		}
		return total;
	}
	
	public int calcularTotalGestores() {
		int total = 0;
		for (int i=0; i<tamanho; i++) {
			if (lista[i] instanceof Gestor) {
				total++;
			}
		}
		return total;
	}
	
	public int calcularTotalEmpregadosPorTipo(String tipo) {
		int total = 0;
		for (int i=0; i<tamanho; i++) {
			if (lista[i].getClass().getName().equalsIgnoreCase(tipo)) {
				total++;
			}
		}
		return total;
	}

	public boolean verificarExiste(int codigo) {
		for (int i=0; i<tamanho; i++) {
			if (lista[i].getCodigo() == codigo) {
				return true;
			}
		}
		return false;
	}
	
	public Empregado obterPorCodigo(int codigo) {
		for (int i=0; i<tamanho; i++) {
			Empregado e = lista[i];
			if (e.getCodigo() == codigo) {
				return e;
			}
		}
		return null;
	}

}
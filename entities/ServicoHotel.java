package entities;

public interface ServicoHotel {

	double calcularCusto(int dias);
	double calcularCusto(int dias, boolean extra);
	String obterTipo();
	void exibirInfo();
	
}

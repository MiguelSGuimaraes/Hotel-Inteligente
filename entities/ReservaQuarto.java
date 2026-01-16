package entities;

public class ReservaQuarto extends ServicoBase implements ServicoHotel {
	
	private String tipoQuarto;

	public ReservaQuarto(String nome, String descricao, String tipoQuarto, double precoBase) {
		super(nome, descricao, precoBase);
		this.tipoQuarto = tipoQuarto;
	}

	public String getTipoQuarto() {
		return tipoQuarto;
	}

	public void setTipoQuarto(String tipoQuarto) {
		this.tipoQuarto = tipoQuarto;
	}
	
	@Override
	public double calcularCusto(int dias) {
		return dias * 200;
	}
	
	@Override
	public double calcularCusto(int dias, boolean extra) {
		double custo = calcularCusto(dias);
		if(extra) {
			custo += dias * 50;
		} return custo;
	}
	
	@Override
	public String obterTipo() {
		return "Reserva de quarto";
	}
	
	@Override
	public void exibirInfo() {
		super.exibirInfo();
		System.out.println("Tipo de quarto: " + tipoQuarto);
		System.out.println();
	}
	
	

}

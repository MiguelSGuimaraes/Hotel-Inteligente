package entities;

public class PedidoRefeicao extends ServicoBase implements ServicoHotel {

	private String tipoRefeicao;

	public PedidoRefeicao(String nome, String descricao, String tipoRefeicao, double precoBase) {
		super(nome, descricao, precoBase);
		this.tipoRefeicao = tipoRefeicao;
	}

	public String getTipoRefeicao() {
		return tipoRefeicao;
	}

	public void setTipoRefeicao(String tipoRefeicao) {
		this.tipoRefeicao = tipoRefeicao;
	}
	
	@Override
	public double calcularCusto(int dias) {
		return dias * 50;
	}
	
	@Override
	public double calcularCusto(int dias, boolean extra) {
		double custo = calcularCusto(dias);
		if(extra) {
			custo += dias * 20;
		} return custo;
	}
	
	@Override
	public String obterTipo() {
		return "Pedido de refeicao";
	}
	
	@Override
	public void exibirInfo() {
		super.exibirInfo();
		System.out.println("Tipo de refeicao: " + tipoRefeicao);
		System.out.println();
	}
}

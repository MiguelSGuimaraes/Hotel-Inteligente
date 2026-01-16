package entities;

public class ControleClimatizacao extends ServicoBase implements ServicoHotel {
	
	private String tipoClimatizacao;

	public ControleClimatizacao(String nome, String descricao, String tipoClimatizacao, double precoBase) {
		super(nome, descricao, precoBase);
		this.tipoClimatizacao = tipoClimatizacao;
	}

	public String getTipoClimatizacao() {
		return tipoClimatizacao;
	}

	public void setTipoClimatizacao(String tipoClimatizacao) {
		this.tipoClimatizacao = tipoClimatizacao;
	}
	
	@Override
	public double calcularCusto(int dias) {
		return dias * 20;
	}
	
	@Override
	public double calcularCusto(int dias, boolean extra) {
		double custo = calcularCusto(dias);
		if(extra) {
			custo += dias * 10;
		} return custo;
	}
	
	@Override
	public String obterTipo() {
		return "Controle de climatizacao";
	}
	
	@Override
	public void exibirInfo() {
		super.exibirInfo();
		System.out.println("Tipo de climatizacao: " + tipoClimatizacao);
		System.out.println();
	}

}

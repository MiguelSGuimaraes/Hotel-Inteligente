package entities;

public abstract class ServicoBase implements ServicoHotel {

	private String nome;
	private String descricao;
	private double precoBase;
	
	public ServicoBase(String nome, String descricao, double precoBase) {
		this.nome = nome;
		this.descricao = descricao;
		this.precoBase = precoBase;
	}
	
	@Override
	public void exibirInfo() {
		System.out.println("Informacoes do servico: ");
		System.out.println("Nome: " + nome);
		System.out.println("Descricao: " + descricao);
		System.out.println("Preco base " + precoBase);
	}
	
	
}

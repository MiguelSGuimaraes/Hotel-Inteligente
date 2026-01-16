package application;

import java.util.Scanner;

import entities.ControleClimatizacao;
import entities.PedidoRefeicao;
import entities.ReservaQuarto;
import entities.ServicoBase;

public class HotelInteligente {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		ServicoBase quarto = new ReservaQuarto("Quarto 1", "Quarto super aconchegante com vista para a piscina e cama de casal", "Suite", 200.00);
		ServicoBase refeicao = new PedidoRefeicao("Parmegiana", "Carro chefe da casa", "Jantar", 50.00);
		ServicoBase clima = new ControleClimatizacao("Ar condicionado","Climatizacao ideal para o seu quarto", "Refrigeracao", 20.00);
		
		System.out.print("Digite o numero de dias: ");
        int dias = sc.nextInt();
        exibirCusto(quarto, dias);
        exibirCusto(refeicao, dias);
        exibirCusto(clima, dias);
        
		
		sc.close();
		
	}
	
	
	private static void exibirCusto( ServicoBase s, int dias) {
		System.out.println("\nTipo: " + s.obterTipo());
		s.exibirInfo();
		System.out.println("Custo sem servicos extras: R$" + s.calcularCusto(dias));
        System.out.println("Custo com servicos extras: R$" + s.calcularCusto(dias, true));
	}

}

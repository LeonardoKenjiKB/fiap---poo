package br.com.objetocarteira.main;

import br.com.objetocarteir.model.Carteira;

public class SistemaPrincipal {

	public static void main(String[] args) {
		Carteira carteira1 = new Carteira("Marrom", "Couro");
		System.out.println("Nova quantia de dinheiro carteira 1");
		carteira1.inserirDinheiro(25.50);
		
		Carteira carteira2 = new Carteira("Preta", "Sintético");
		System.out.println("Nova quantia de dinheiro carteira 2");
		carteira2.inserirDinheiro(45.50);
		
		
			
		System.out.println("--- Sistema Carteira ---");
		System.out.println("Carteira 1");
		System.out.println("Cor: " + carteira1.cor + " | Quantia de Dinheiro: " + carteira1.dinheiro + " | Material: " + carteira1.material);
			
		System.out.println("Carteira 2");
		System.out.println("Cor: " + carteira2.cor + " | Quantia de Dinheiro: " + carteira2.dinheiro + " | Material: " + carteira2.material);
		
		System.out.println("Pagando Carteira 1");
		carteira1.pagar(15);
		
		System.out.println("Pagando com Carteira 2");
		carteira2.pagar(23.5);
	

	}

}

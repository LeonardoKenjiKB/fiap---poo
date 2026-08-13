package br.com.objetocarteira.main;

import br.com.objetocarteir.model.Carteira;

public class SistemaPrincipal {

	public static void main(String[] args) {
		Carteira carteira1 = new Carteira();
		carteira1.cor = "Marrom";
		carteira1.tamanho = 6.2;
		carteira1.material = "Couro";
			
			
		Carteira carteira2 = new Carteira();
		carteira2.cor = "Preta";
		carteira2.tamanho = 5.8;
		carteira2.material = "Sintetico";
			
		System.out.println("--- Sistema Carteira ---");
		System.out.println("Carteira 1");
		System.out.println("Cor: " + carteira1.cor + " | Tamanho: " + carteira1.tamanho + " | Material: " + carteira1.material);
			
		System.out.println("Carteira 2");
		System.out.println("Cor: " + carteira2.cor + " | Tamanho: " + carteira2.tamanho + " | Material: " + carteira2.material);
			
	

	}

}

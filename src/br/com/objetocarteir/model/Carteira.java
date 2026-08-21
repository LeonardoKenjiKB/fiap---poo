package br.com.objetocarteir.model;

public class Carteira {
	public String cor;
	public String material;
	public double dinheiro;
	
	public Carteira(String cor, String material) {
		this.cor = cor;
		this.material = material;
		this.dinheiro = 0.00;
		}
	
	public void inserirDinheiro(double valor) {
		if (valor <= 0) {
			System.out.println("Erro: O valor deve ser maior do que zero");
			return;
		}
		this.dinheiro += valor;
		System.out.println("Nova quantia inserida");
	}
	
	public void pagar(double custo) {
		if(custo <= 0) {
			System.out.println("Erro: O custo é inválido");
			return;
		}
		if(this.dinheiro < custo) {
			System.out.println("Erro: Saldo insuficiente para pagar");
			return;
		}
		this.dinheiro -= custo;
		System.out.println("Pagamento feito com sucesso. Quantia restante: " + this.dinheiro);
	}

}

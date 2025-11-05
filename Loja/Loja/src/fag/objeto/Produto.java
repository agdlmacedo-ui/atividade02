package fag.objeto;

public class Produto {
	
	private String nome_produto;
	private double preco;
	private int estoque;

	public Produto() {
		// TODO Auto-generated constructor stub
	}

	public Produto(String nome_produto, double preco, int estoque) {
		this.nome_produto = nome_produto;
		this.preco = preco;
		this.estoque = estoque;
	}

	public String getNome() {
		return nome_produto;
	}

	public void setNome(String nome_produto) {
		if (nome_produto != null && !nome_produto.isBlank()) {
			this.nome_produto = nome_produto;
		}
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		if (preco >= 0) {
			this.preco = preco;
		}
	}
	
	public int getEstoque() {
		return estoque;
	}

	public void setEstoque(int estoque) {
		if (estoque >= 0) {
			this.estoque = estoque;
		}
	}
	
	public void mostrar() {
		System.out.printf("Produto: %s - Preço: %.2f - estoque %d", nome_produto, preco, estoque);
		System.out.println("\n");
	}


}

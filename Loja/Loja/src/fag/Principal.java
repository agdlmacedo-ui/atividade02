package fag;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import fag.objeto.Produto;

public class Principal {
	
	static Scanner scan = new Scanner(System.in);
	static List<Produto> estoque = new ArrayList<>();
	static double saldo_total = 400;
	static int qtdNotas50 = 5;
	static int qtdNotas20 = 5; 
	static int qtdNotas10 = 5;
	
	public static void main(String[] args) {
		MostrarMenu();
	}
	
	public static void MostrarMenu() {
		int opcao = 10;
		
		do {
			System.out.println("========== MENU =========");
			System.out.println("1 - Cadastrar produto");
			System.out.println("2 - Listar produtos");
			System.out.println("3 - Realizar venda");
			System.out.println("4 - Exibir saldo");
			System.out.println("0 - Fechar sistema");
			opcao = scan.nextInt();
			verificarOpcao(opcao);
		}while (opcao != 0);
	}
	
	public static void verificarOpcao (int opcao) {
		switch (opcao) {
		case 0:
			System.out.println("Obrigado por utilizar o sistema!");
			break;
		
		case 1:
			CadastrarProduto();
			break;
			
		case 2:
			ListarProdutos();
			break;
			
		case 3:
			Venda();
			break;
			
		case 4:
			exibir_saldo();
			break;
			
		 default:
			 System.out.println("Selecione uma opção valida");
			 break;
		}
	}
	
	public static void exibir_saldo() {
		System.out.println("Saldo total: " + saldo_total);
		System.out.println("Notas de 10: " + qtdNotas10);
		System.out.println("Notas de 20: " + qtdNotas20);
		System.out.println("Notas de 50: " + qtdNotas50);
	}
	
	public static void Venda() {
		ListarProdutos();
		if (estoque.size() <= 0) {
			System.out.println("Estoque vazio.");
			return;
		}
		
		System.out.println("Digite a posição do produto a ser vendido: ");
		int escolha = scan.nextInt();
		scan.nextLine();
		
		if (escolha > estoque.size() || escolha < 0) {
			System.out.println("Produto não encontrado!");
			return;
		}
		
		Produto produtoEscolhido = estoque.get(escolha - 1);//objeto para armazenar o produto escolhido
		
		System.out.println("Digite a quantidade de itens a ser vendido:");
		int quantidade = scan.nextInt();
		
		if (quantidade > produtoEscolhido.getEstoque()) {
			System.out.println("Estoque indisponível");
			return;
		}
		
		if (quantidade <= 0) {
			System.out.println("Valor inválido!");
			return;
		}
		
		
		double valor_carrinho = quantidade * produtoEscolhido.getPreco();
		
		int estoque_atual = produtoEscolhido.getEstoque();
		
		produtoEscolhido.setEstoque(estoque_atual - quantidade);
		
		System.out.println("Valor a ser pago: " + valor_carrinho);
		Pagamento(valor_carrinho);
	}
	
	public static void Pagamento(double carrinho) {
		System.out.println("Informe o valor pago pelo cliente:");
		double valor_pago = scan.nextDouble();
		
		if (valor_pago <= 0) {
			System.out.println("Erro!");
		}
		
		else if (valor_pago < carrinho){
			System.out.println("Dinheiro insuficiente!");
		}
		
		else {
			double troco = valor_pago - carrinho;
			System.out.println("Compra feita com sucesso!");
			System.out.printf("troco: %.2f\n", troco);
			
				saldo_total = saldo_total + (valor_pago - troco);
				devolver_troco(troco);
		}	
	}
	
	public static void devolver_troco(double troco) { 
		if (troco == 0) {
			System.out.println("Compra finalizada com sucesso!");
		}
		
		else {
			System.out.println("Devolva o troco corretamente");
		}
	}
	
	public static void PopularCaixa() {
		
	}
	
	public static void CadastrarProduto() {
		Produto novoproduto = new Produto();
		scan.nextLine();
		System.out.println("Digite o nome do produto:");
		String nome = scan.nextLine();
		for (int x = 0; x < estoque.size(); x++) {
			if (estoque.get(x).getNome().toLowerCase().equals(nome)) {
				System.out.println("Produto ja cadastrado!");
				return;
			}
		}
		novoproduto.setNome(nome);
		System.out.println("Digite o valor do produto:");
		novoproduto.setPreco(scan.nextDouble());
		System.out.println("Digite a quantidade de " +  novoproduto.getNome() + "(s) disponiveis no estoque:");
		novoproduto.setEstoque(scan.nextInt());
		estoque.add(novoproduto);
	}
	
	public static void ListarProdutos() {
		for(int i = 0; i < estoque.size(); i++) {
			System.out.printf("Item %d - ", i + 1);
			estoque.get(i).mostrar();
		}
	}
}

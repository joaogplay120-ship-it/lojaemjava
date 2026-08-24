package exercicio;

public class ProdutoFinder {

	public static void produtoFinder(Produto produto) {
		
		System.out.println("Consultar produto");
		
		if (produto == null) {
			System.out.println("Nenhum produto cadastrado!");
			return;
		}
		
		System.out.println("Produto chamado -> " + produto.nome);
		System.out.println("O preco do produto é -> " + produto.preco);
		System.out.println("A quantidade de produtos e -> " + produto.quantidade);
		
	}

}

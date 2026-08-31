package exercicio;

import java.util.Scanner;

public class CalcularProduto {

	public static void calculadora(Produto produto) {
		
		
		Scanner entradaCalvicie = new Scanner (System.in);
		
		System.out.println("Calcular Produto");
		
		if (produto == null) {
			System.out.println("Nenhum produto cadastrado!");
			return;
		}
		
		System.out.println("Digite o nome -> ");
		
		produto.nome = entradaCalvicie.nextLine();
		
		System.out.println("Preco -> ");
		
		produto.preco = entradaCalvicie.nextDouble();

		System.out.println("Digite a quantidade -> ");
		
		produto.quantidade = entradaCalvicie.nextInt();
		
		produto.tudinPapi = produto.preco * produto.quantidade;
		
		System.out.println("Produto chamado -> " + produto.nome);
		System.out.println("O preco do produto é -> " + produto.preco);
		System.out.println("A quantidade de produtos e -> " + produto.quantidade);
		System.out.println("Valor a ser pago -> " + produto.tudinPapi);

	}

}

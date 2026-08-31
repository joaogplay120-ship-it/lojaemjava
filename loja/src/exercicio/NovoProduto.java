package exercicio;

import java.util.Scanner;

public class NovoProduto {
	
	public static Produto novoProduto(Scanner entradaCalvicie) {
		
		
		System.out.println("===Lojao do jao===");
		
		Produto produto = new Produto();	
		
		System.out.println("Digite o nome -> ");
		
		produto.nome = entradaCalvicie.nextLine();
		
		System.out.println("Preco -> ");
		
		produto.preco = entradaCalvicie.nextDouble();

		System.out.println("Digite a quantidade -> ");
		
		produto.quantidade = entradaCalvicie.nextInt();
		
		produto.tudinPapi = produto.preco * produto.quantidade;
		entradaCalvicie.nextLine();
		
		System.out.println("Produto cadastrado!");
		
		return produto;
	}

}

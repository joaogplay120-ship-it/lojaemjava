package exercicio;

import java.util.Scanner;

public class VerificarEstoque {
	
	public static void estoque(Produto produto) {
		
		Scanner entradaCalvicie = new Scanner (System.in);
		
		System.out.println("==Verifique o estoque dos seus produtos aqui :) ==");
		
		if (produto == null) {
			System.out.println("Nenhum produto cadastrado!");
			return;
		}
		
		System.out.println("Digite o nome -> ");
	
		produto.nome = entradaCalvicie.nextLine();	
		
		System.out.println("Digite a quantidade -> ");
		
		produto.quantidade = entradaCalvicie.nextInt();
		
		if (produto.quantidade >=  20) {
			System.out.println("Estoque suficiente");
		} else if (produto.quantidade > 0) {
			System.out.println("Estoque baixo!");
		} else {
			System.out.println("Produto sem estoque!");
		}
		
		
	}
}

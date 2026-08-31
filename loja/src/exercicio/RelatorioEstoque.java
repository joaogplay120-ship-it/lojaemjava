package exercicio;

import java.util.Scanner;

public class RelatorioEstoque {

	public static void relatorio(String[] args) {
		int quantidadeProd;
	
		Scanner entradaCalvicie = new Scanner (System.in);
		
		System.out.println("Quantos produtos deseja analisar??");
		
		quantidadeProd = entradaCalvicie.nextInt();
		
		int okStock = 0;
		int lowStock = 0;
		int noStock = 0;
		double totalStock = 0;
		
		
		
		for(int i = 1; i <= quantidadeProd; i++) {
			
			entradaCalvicie.nextLine();
			
			System.out.println("Nome -> ");
			String nome = entradaCalvicie.nextLine();
			
			System.out.println("Preço: R$ ");
			double preco = entradaCalvicie.nextDouble();
			
			System.out.println("Quantidade em estoque -> ");
			int quantidade = entradaCalvicie.nextInt();
			
			double totalProd = preco * quantidade;
			
			totalStock = totalStock + totalProd;
			
			if (quantidade >= 20) {
				System.out.println("Estoque Suficiente!");
				okStock++;
			} else if (quantidade > 0) {
				System.out.println("Estoque Baixo!");
				lowStock++;
			} else {
				System.out.println("Sem estoque!");
				noStock++;
			}
			System.out.println("Preço = " + totalProd);
		}
		System.out.println("\t=====================");
		System.out.println("\tRelatório de estoque");
		System.out.println("\t=====================");
		
		System.out.println("Produtos analisados -> " + quantidadeProd);
		
		System.out.println("Estoque suficiente -> " + okStock);
		System.out.println("Estoque baixo -> " + lowStock);
		System.out.println("Sem estoque -> " + noStock);
		System.out.println("Valor Total do Estoque -> " + totalStock);
		
	}

}

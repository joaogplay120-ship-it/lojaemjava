package exercicio;

import java.util.Scanner;

public class MenuLoja {

	public static void menu(String[] args) {
		
		Scanner entradaCalvicie = new Scanner (System.in);
		Produto produto = null;
		
		int opcao = -1;
		
		while(opcao != 0) {
		
		
		System.out.println("==========================");
		System.out.println("\tSISTEMA DA LOJA");
		System.out.println("==========================");
		System.out.println("1- Cadastrar produto");
		System.out.println("2- Consultar produto");
		System.out.println("3- Verificar estoque");
		System.out.println("4- Calcular valor do estoque");
		System.out.println("5- Relatório de estoque");
		System.out.println("0- Sair");
		System.out.println("==========================");
		
		
		opcao = entradaCalvicie.nextInt();
		
		entradaCalvicie.nextLine();
		
		
		switch(opcao) {
			case 1:
				produto = produto = NovoProduto.novoProduto(entradaCalvicie);
				break;
			case 2:
				ProdutoFinder.produtoFinder(produto);
			break;
			
			case 3:
				VerificarEstoque.estoque(produto);
			break;
			
			case 4:
				CalcularProduto.calculadora(produto);
			break;
			
			case 5:
				RelatorioEstoque.relatorio(args);
			
			case 0:
				System.out.println("Tchau!");
			break;
			
			default:
				System.out.print("Ta de ko paekkkkkk\n");
			}
		}
		
		System.out.println("Sistema encerrado");
		
		
	}

}

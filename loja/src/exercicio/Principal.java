package exercicio;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {

		Scanner entradaCalvicie = new Scanner(System.in);
		
		MenuLoja.menu(args);
		
		entradaCalvicie.close();
		
	}

}

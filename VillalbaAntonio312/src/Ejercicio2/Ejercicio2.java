/*
 * autor: Antonio Villalba Gordillo
 * fecha:31/10/25
 *un programa que determina si 2 textos son iguales
 */
package Ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {
	public static void main (String args[]) {
		
		Scanner entradaTeclado = new Scanner(System.in);
		String texto1;
		String texto2;
		
		boolean igualCap=false;
		boolean igual=false;
		
		
	
		System.out.println("ponga un texto 1: ");
		texto1=entradaTeclado.nextLine();
		System.out.println("ponga un texto 2: ");
		texto2=entradaTeclado.nextLine();
		
		igual = texto1.equals(texto2);
		
		igualCap=texto1.equalsIgnoreCase(texto2);
		
		if (igual==true) {
			System.out.println("son exactamente iguales");
		}
		else if (igualCap==true) {
			System.out.println("son iguales salvo por las mayusculas");
		}else {
			System.out.println("no son iguales");
		}
	
		
		
		entradaTeclado.close();
	}

}

/*
 * autor: Antonio Villalba Gordillo
 * fecha:31/10/25
 *un programa que cuenta cuantas As, Es, Is...
 */
package Ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {
	public static void main (String args[]) {
		
		Scanner entradaTeclado = new Scanner(System.in);
		String texto;
		int cantA=0, cantE=0, cantI=0, cantO=0, cantU=0;
		
		
		
		
	
		System.out.println("inserte texto: ");
		texto=entradaTeclado.nextLine();
		texto=texto.toUpperCase();
		//aqui me he quedado  (ademas hay que recorrerlo con un for y un .leng)
		for (int i=0;i<texto.length();i++) {
			switch (texto.charAt(i)) {
			
			case 'A':
				cantA++;
				break;
			case 'E':
				cantE++;
				break;
			case 'I':
				cantI++;
				break;
			case 'O':
				cantO++;
				break;
			case 'U':
				cantU++;
				break;
				
			}
		}
		

		
		System.out.println("cantidad de 'A's: "+cantA);
		System.out.println("cantidad de 'E's: "+cantE);
		System.out.println("cantidad de 'I's: "+cantI);
		System.out.println("cantidad de 'O's: "+cantO);
		System.out.println("cantidad de 'U's: "+cantU);
		

		
		
		entradaTeclado.close();
	}

}

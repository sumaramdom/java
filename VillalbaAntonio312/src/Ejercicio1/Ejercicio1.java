/*
 * autor: Antonio Villalba Gordillo
 * fecha:31/10/25
 *un programa que te separa los espacios en un texto.
 */
package Ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {
	public static void main (String args[]) {
		
		Scanner entradaTeclado = new Scanner(System.in);
		String texto;
		
		
		
		
	
		System.out.println("ponga un texto: ");
		texto=entradaTeclado.nextLine();
		// hay que utilizar el split
		
		String [] palabras =texto.split(" ");//con split tengo que especificar cual es el separador, en este caso un espacio

		for (int i =0;i<palabras.length;i++) {
		
			System.out.println(palabras[i]);
		
		}
		
	
		
		
		entradaTeclado.close();
	}
}

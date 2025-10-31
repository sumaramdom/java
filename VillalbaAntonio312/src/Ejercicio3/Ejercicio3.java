/*
 * autor: Antonio Villalba Gordillo
 * fecha:31/10/25
 *un programa que junta las 3 primeras letras del nombre y apellidos en mayusculas(antonio villalba gordillo=> ANTVILGOR)
 */
package Ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {
	public static void main (String args[]) {
		
		Scanner entradaTeclado = new Scanner(System.in);
		String nombre;
		String apellido1;
		String apellido2;
		String resultado;
		
		
		
		
	
		System.out.println("inserte nombre: ");
		nombre=entradaTeclado.nextLine();
		System.out.println("inserte apellido 1: ");
		apellido1=entradaTeclado.nextLine();
		System.out.println("inserte apellido 2: ");
		apellido2=entradaTeclado.nextLine();

		
		resultado=nombre.substring(0,3)+apellido1.substring(0,3)+apellido2.substring(0,3);
		resultado=resultado.toUpperCase();
	
		
		System.out.println(resultado);
		
		
		entradaTeclado.close();
	}

}

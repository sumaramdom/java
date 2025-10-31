/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase crea 100 numeros y luego pide al usuario cuales de ellos son superiores
 */
package Ejercicio8;

import java.util.Scanner;

public class Ejercicio8 {
	public static void main (String args[]) {
		
		Scanner entradaTeclado = new Scanner(System.in);
		final int TOTAL =100;
		double[] numeros = new double[TOTAL];
		double val;
		int contador=0;
		
		System.out.println("indique un numero entre 0 y 1 (double)");
		val=entradaTeclado.nextDouble();
		
		for (int i=0;i<TOTAL;i++) {
			numeros[i]=Math.random();
			if (numeros[i]>val) {
				contador++;
			}
		}
		System.out.println(contador+" son superiores a "+val);
		
		
		
			
			
			
			
		
		

		entradaTeclado.close();
	}
}

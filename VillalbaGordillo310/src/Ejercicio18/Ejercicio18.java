/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase crea 30 valores aleatorios entre 1 y 9, luego los ordena y los muestra en pantalla
 */
package Ejercicio18;

import java.util.Arrays;

public class Ejercicio18 {
	public static void main (String args[]) {
		final int TOTAL =30;
		double[] numeros = new double[TOTAL];
		
		for(int i=0;i<TOTAL;i++) {
			numeros[i]=Math.random()*9;
		}
	
		Arrays.sort(numeros);
		
		for(int i=0;i<TOTAL;i++) {
			System.out.println("posicion "+i+": "+numeros[i]);
		}
		
	}

}

/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase rankea la puntuacion aleatoria de 8 jugadores
 */
package Ejercicio19;

import java.util.Arrays;

public class Ejercicio19 {
	public static void main (String args[]) {
		final int TOTAL =8;
		int[] jugadoresPun = new int[TOTAL];
		
		for(int i=0;i<TOTAL;i++) {
			jugadoresPun[i]=(int)(Math.random()*1800)+1000;
		}
	
		Arrays.sort(jugadoresPun);
		
		for(int i=TOTAL-1;i>-1;i--) {//se le resta 1 porque el array empieza en 0
			System.out.println("posicion "+(TOTAL-i)+":  "+jugadoresPun[i]);
		}
		
	}

}
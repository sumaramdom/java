/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase crea 100 numeros aleatorios entre 1 y 10, y luego pide un numero del mismo rango, entonces este dice donde esta entre medias
 */
package Ejercicio9;

import java.util.Scanner;

public class Ejercicio9 {
	public static void main (String args[]) {
			
		Scanner entradaTeclado = new Scanner(System.in);
		final int TOTAL =100;
		int[] numeros = new int[TOTAL];
		int val;
		
		System.out.println("indique un numero entre 1 y 10 (int)");
		val=entradaTeclado.nextInt();
		for (int i=0;i<TOTAL;i++) {
			numeros[i]=(int)(Math.random()*10)+1;
			if (val==numeros[i]) {
				System.out.println("pos "+i+" val "+numeros[i]+"\t");
			}
		}
		
		
		
			
			
			
			
		
		

		entradaTeclado.close();
	}
}

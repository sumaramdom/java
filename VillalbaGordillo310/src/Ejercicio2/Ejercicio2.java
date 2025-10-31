/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase pide numeros y muestra la suma de ellos
 */
package Ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {
	public static void main (String args[]) {
		final int TOTAL_NUM =10;
		Scanner entradaTeclado = new Scanner(System.in);
		
		int[] numeros = new int[TOTAL_NUM];
		int suma=0;
		for (int posArray=0;posArray < TOTAL_NUM;posArray++) {
			System.out.println("numero "+(posArray+1));//se le suma uno ya que el array empieza en 0
			numeros[posArray]=entradaTeclado.nextInt();
			suma=suma+numeros[posArray];
			
		}
		
		
		
		System.out.println("la suma total de los numeros es: "+suma);
		entradaTeclado.close();
	}
}


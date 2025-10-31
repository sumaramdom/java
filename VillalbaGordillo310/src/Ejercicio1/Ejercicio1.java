/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase pide numeros y luego te los suelta
 */
package Ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {
	public static void main (String args[]) {
		final int TOTAL_NUM =10;
		Scanner entradaTeclado = new Scanner(System.in);
		
		int[] numeros = new int[TOTAL_NUM];
		for (int posArray=0;posArray < TOTAL_NUM;posArray++) {
			System.out.println("numero "+(posArray+1));//se le suma uno ya que el array empieza en 0
			numeros[posArray]=entradaTeclado.nextInt();
		}
		for (int posArray=0;posArray < TOTAL_NUM;posArray++) {
			System.out.println("en posicion "+(posArray +1)+": "+numeros[posArray]);//se le suma uno ya que el array empieza en 0
		}
		entradaTeclado.close();
	}
}

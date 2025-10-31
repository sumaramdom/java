/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase pide numeros y muestra el mayor y el menor entre ellos
 */
package Ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {
	public static void main (String args[]) {
		final int TOTAL_NUM =10;
		Scanner entradaTeclado = new Scanner(System.in);
		
		int[] numeros = new int[TOTAL_NUM];
		int minNum;
		int maxNum;
		for (int posArray=0;posArray < TOTAL_NUM;posArray++) {
			System.out.println("numero "+(posArray+1));//se le suma uno ya que el array empieza en 0
			numeros[posArray]=entradaTeclado.nextInt();
			
			
		}
		maxNum=numeros[0];
		minNum=numeros[0];
		for (int posArray=0;posArray < TOTAL_NUM;posArray++) {
			
			if (numeros[posArray]>=maxNum) {
				maxNum=numeros[posArray];
			}
			if (numeros[posArray]<=minNum) {
				minNum=numeros[posArray];
			}
			
		}
		
		
		System.out.println("el mayor numero del array es "+maxNum+" y el menor "+minNum);
		entradaTeclado.close();
	}
}
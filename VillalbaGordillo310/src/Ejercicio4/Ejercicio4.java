/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase pide numeros y muestra la suma de ellos separando los positivos de los negativos
 */
package Ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {
	public static void main (String args[]) {
		final int TOTAL_NUM =20;
		Scanner entradaTeclado = new Scanner(System.in);
		
		int[] numeros = new int[TOTAL_NUM];
		int sumaPos=0;
		int sumaNeg=0;
		for (int posArray=0;posArray < TOTAL_NUM;posArray++) {
			System.out.println("numero "+(posArray+1));//se le suma uno ya que el array empieza en 0
			numeros[posArray]=entradaTeclado.nextInt();
			if (numeros[posArray]<0) {
				sumaNeg=sumaNeg+numeros[posArray];
			}
			else {
				sumaPos=sumaPos+numeros[posArray];
			}
			
			
		}
		
		
		
		System.out.println("la suma total de los numeros positivos es: "+sumaPos+" y de los negativos "+sumaNeg);
		entradaTeclado.close();
	}
}


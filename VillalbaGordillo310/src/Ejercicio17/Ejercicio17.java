/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase pedira 20 numeros, los 10 primeros en un array y los otros 10 en otro array, luego compararlos y ver si son iguales
 */
package Ejercicio17;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio17 {
	public static void main (String args[]) {
		
		Scanner entradaTeclado = new Scanner(System.in);
		int[] array1 = new int[10];
		int[] array2 = new int[10];
		boolean iguales=true;
		
		
		for(int i=0;i<10;i++) {
			System.out.println("indique posicion "+i+" del array1");
			array1[i]=entradaTeclado.nextInt();
		}
		for(int i=0;i<10;i++) {
			System.out.println("indique posicion "+i+" del array2");
			array2[i]=entradaTeclado.nextInt();
		}
		for(int i=0;i<10;i++) {
			if (array1[i]!=array2[i]) {
				iguales=false;
			}
		}
		if (iguales==true) {
			System.out.println("todos son iguales");
		}else {
			System.out.println("1 o mas posiciones no son iguales");
		}
		
		
		
		
		
		
		entradaTeclado.close();
		
	}
}

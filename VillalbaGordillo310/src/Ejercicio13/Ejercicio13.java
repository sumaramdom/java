/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase pide 2 variables de enteros, una es con la que empieza y otra le suma a la primera variable, asi hasta lo que pida el usuario
 */
package Ejercicio13;

import java.util.Scanner;

public class Ejercicio13 {
	public static void main (String args[]) {
		
		Scanner entradaTeclado = new Scanner(System.in);
		int tamArray;
		int val1;
		int val2;
		System.out.println("indique tamaño array");
		tamArray=entradaTeclado.nextInt();
		
		
		int[] array = new int[tamArray];
		
		System.out.println("indique valor 1");
		val1=entradaTeclado.nextInt();
		System.out.println("indique valor2");
		val2=entradaTeclado.nextInt();
		for(int i=0;i<tamArray;i++) {
			array[i]=val1;
			val1=val1+val2;
		}
		for(int i=0;i<tamArray;i++) {
			System.out.println("valor "+(i+1)+": "+array[i]);
		}
		
		
		
		entradaTeclado.close();
		
	}

}

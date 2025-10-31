/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase pide al usuario 2 numeros, uno la distancia del array y otro para colocar ese valor en todos los huecos del array, luego lo muestra en pantalla
 */
package Ejercicio15;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio15 {
	public static void main (String args[]) {
		
		Scanner entradaTeclado = new Scanner(System.in);

		int tam;
		int val;
		System.out.println("indique el tamaño array");
		tam=entradaTeclado.nextInt();
		System.out.println("indique que valor tendra cada celda");
		val=entradaTeclado.nextInt();
		
		
		int[] array = new int[tam];
		
		
			Arrays.fill(array,val);
		
		for(int i=0;i<tam;i++) {
			System.out.println("valor "+(i+1)+": "+array[i]);
		}
		entradaTeclado.close();
		
	}
}

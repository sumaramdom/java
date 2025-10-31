/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase pide dos numeros y hace x variables con un valor de y
 */
package Ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {
	public static void main (String args[]) {
		int duracion;
		int valor;
		Scanner entradaTeclado = new Scanner(System.in);
		
		System.out.println("indique numero de variables (duracion)");
		duracion=entradaTeclado.nextInt();
		System.out.println("indique el numero dentro de las variables (valor)");
		valor=entradaTeclado.nextInt();
		
		int[] numeros = new int[duracion];

		for (int posArray=0;posArray < duracion;posArray++) {
			numeros[posArray]=valor;
			System.out.println("numero "+(posArray+1)+" :"+numeros[posArray]);
			
			
			
			
			
		}
		

		entradaTeclado.close();
	}
}
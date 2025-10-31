/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase pide dos numeros y hace un array con los numeros que tenga de diferencia
 */
package Ejercicio7;

import java.util.Scanner;

public class Ejercicio7 {
	public static void main (String args[]) {
		int val1;
		int val2;
		int total=0;
		Scanner entradaTeclado = new Scanner(System.in);
		
		System.out.println("indique el numero 1");
		val1=entradaTeclado.nextInt();
		System.out.println("indique el numero 2");
		val2=entradaTeclado.nextInt();
		if (val1>val2) {
			total=val1-val2+1;
		}else if (val1<val2) {
			total=val2-val1+1;
		}else {//en ambos casos se le suma 1 porque no incluye el ultimo numero
			System.out.println("error");
		}
		
		
	int[] numeros = new int[total];
		

		for (int posArray=0;posArray < total;posArray++) {
			if (val1<val2) {
				numeros[posArray]=posArray+val1;
				System.out.println("numero "+(posArray+1)+" :"+numeros[posArray]);;
			}else {
				;
			numeros[posArray]=posArray+val2;
			System.out.println("numero "+(posArray+1)+" :"+numeros[posArray]);//lo mismo aqui, se le suma uno para que llege al ultimo numero
			
			
			
			}
			
		}
		

		entradaTeclado.close();
	}
}
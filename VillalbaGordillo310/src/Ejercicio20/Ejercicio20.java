/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase crea 1000 valores aleatorios entre el 0 y el 99, luego le preguntas al usuario un valor y dice si aparece y cuantas veces aparece
 */
package Ejercicio20;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio20 {
	public static void main (String args[]) {
		Scanner entradaTeclado = new Scanner(System.in);
		final int TOTAL =1000;
		int[] numero = new int[TOTAL];
		int val;
		int repe=0;
		
		for(int i=0;i<TOTAL;i++) {
			numero[i]=(int)(Math.random()*100);
		}
		System.out.println("indique un numero");
		val=entradaTeclado.nextInt();
		
		for(int i=0;i<TOTAL;i++) {
			if(numero[i]==val) {
				repe++;
			}
		}

		if(repe==0) {
			System.out.println("no se ha encontrado ese numero");
		}else {
			System.out.println("se ha encontrado ese numero un total de "+repe+" veces");
		}
	
		
		entradaTeclado.close();
		
	}
}

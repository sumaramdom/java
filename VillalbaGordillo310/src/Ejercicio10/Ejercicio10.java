/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase crea x numeros que son alturas y las clasifica
 */
package Ejercicio10;

import java.util.Scanner;

public class Ejercicio10 {
	public static void main (String args[]) {
		int val1;
		double media=0;
		double max=0;
		double min=1000000;
		int contMax=0;
		int contMin=0;
		
		Scanner entradaTeclado = new Scanner(System.in);
		
		System.out.println("cuantas alturas quiere declarar");
		val1=entradaTeclado.nextInt();
		
		
		
	double[] alturas = new double[val1];
		

		for (int i=0;i < val1;i++) {
			
			alturas[i]=(Math.random())+1.1;
			//System.out.println(alturas[i]); //debug
			media=media+alturas[i];
			if (alturas[i]>max) {
				max=alturas[i];
			}
			if (alturas[i]<min) {
				min=alturas[i];
			}
			
		}
		media=(media/val1);
		System.out.println("altura media: "+media);
		System.out.println("altura maxima: "+max);
		System.out.println("altura minima: "+min);
		
		for(int i=0;i < val1;i++) {
			if(alturas[i]>media) {
				contMax++;
			}
			else if (alturas[i]<media) {
				contMin++;
			}
			
		}
		System.out.println("personas superior a la media: "+contMax);
		System.out.println("personas inferior a la media: "+contMin);
		
		entradaTeclado.close();
	}
}

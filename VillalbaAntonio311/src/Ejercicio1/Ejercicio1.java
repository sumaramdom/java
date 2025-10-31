/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * un array bidimensional 5*5 con lo numeros del 1 al 25
 */
package Ejercicio1;

public class Ejercicio1 {
	public static void main (String args[]) {
		int[][] numero = new int[5][5];
		int cont=1;
		
		for(int i=0;i<5;i++) {
			for(int j=0;j<5;j++) {
				numero[i][j]=cont;
				cont++;
			}
		}
		for(int i=0;i<5;i++) {
			for(int j=0;j<5;j++) {
				System.out.println("posicion "+i+" "+j+": "+numero[i][j]);
				
				
			}
		}
		
	}
}

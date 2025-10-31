/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * un array bidimensional 10*10 con las tablas de multiplicar
 */
package Ejercicio2;

public class Ejercicio2 {
	public static void main (String args[]) {
		int[][] numero = new int[10][10];
	
		
		for(int i=0;i<10;i++) {
			for(int j=0;j<10;j++) {
				numero[i][j]=(1+i)*(1+j);
			
			}
		}
		for(int i=0;i<10;i++) {
			for(int j=0;j<10;j++) {
				System.out.println(+(i+1)+"*"+(1+j)+"="+numero[i][j]);
				
			}
		}
		
	}

}

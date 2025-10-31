/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase crea 100 numeros ordenados y los coloca en otro array al reves
 */
package Ejercicio11;



public class Ejercicio11 {
	public static void main (String args[]) {
		
	
		final int TOTAL=100;
		int[] arra1 = new int[TOTAL];
		int[] arra2 = new int[TOTAL];
		
		
		
		
		
		
		for (int i=0;i < TOTAL;i++) {
			
			arra1[i]=i+1;
			System.out.println("pos "+i+" arra1 "+arra1[i]);
			
		}
		int cont=0;
		for (int i=TOTAL-1;i > 0;i--) {
			
			arra2[i]=arra1[cont];
			System.out.println("pos "+(i)+" arra2 "+arra2[i]);
			cont++;
			
		}
	}
}

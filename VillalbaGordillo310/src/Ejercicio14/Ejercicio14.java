/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase muestra en pantalla un 1, dos 2, tres 3, y asi hasta diez, deve estar guardado en un array
 */
package Ejercicio14;



public class Ejercicio14 {
	public static void main (String args[]) {
	
	
	int[] array = new int[55];
	int cont=0;
	

	for(int i=1;i<11;i++) {
		
		for(int j=0;j<i;j++) {
			array[cont]=i;
			cont++;
		}		
		
	}
	for(int i=0;i<55;i++) {
		System.out.println("valor "+(i+1)+": "+array[i]);
	}
	
	
	
}

}

/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase muestra en pantalla un 1, dos 2, tres 3, y asi hasta diez, deve estar guardado en un array
 */
package Ejercicio16;

import java.util.Arrays;

public class Ejercicio16 {
	public static void main (String args[]) {
		
		
	int[] array = new int[55];
	int cont=1;

	
	/*
	for(int i=1;i<11;i++) {
		
		for(int j=0;j<i;j++) {
			array[cont]=i;
			cont++;
		}		
	
	}
	*/
	for(int i=0;i<10;i++) {
		cont=i+cont;
		
		Arrays.fill(array,cont-1,cont+i,i+1);//hay varios +1 y -1 ya que entre el int que empieza en 1, los numeros empiezan en 1 y el array empieza en 0, hay que añadir +1 o -1 segun si se quiere empezar en 1 o en 0
		
		
		
	}
	for(int i=0;i<55;i++) {
		System.out.println("valor "+(i+1)+": "+array[i]);
	}
	
	
	
}

}

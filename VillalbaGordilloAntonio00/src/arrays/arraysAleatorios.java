/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase crea numeros al azar y los coloca en las posiciones del array
 */


package arrays;

public class arraysAleatorios {
	public static void main (String args[]) {
		final int TOTAL_NUM =20;//esto es una constante, deve ir en mayuscula
		//para crear arrays necesitamos crear una variable por ejemplo int y ponerle corchetes con los corchetes al lado
		int[] numeros = new int[TOTAL_NUM];
		// los for son muy utiles para inicializar todos las posiciones del array
		for (int posArray=0;posArray < TOTAL_NUM;posArray++) {
			numeros[posArray]=(int) (Math.random()*50);
		}
		for (int posArray=0;posArray < TOTAL_NUM;posArray++) {
			System.out.println("en posicion "+posArray +": "+numeros[posArray]);
		}
	}
}

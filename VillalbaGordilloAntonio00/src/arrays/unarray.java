package arrays;

import java.util.Scanner;

public class unarray {
	public static void main (String args[]) {
		final int TOTAL_NUM =20;//esto es una constante, deve ir en mayuscula
		//para crear arrays necesitamos crear una variable por ejemplo int y ponerle corchetes con los corchetes al lado
		int[] numeros = new int[TOTAL_NUM];
	// los for son muy utiles para inicializar todos las posiciones del array
		for (int posArray=0;posArray < TOTAL_NUM;posArray++) {
			numeros[posArray]=0;//con esto todos los numeros del array seran 0
		}
		for (int posArray=0;posArray < TOTAL_NUM;posArray++) {
			System.out.println("en posicion "+posArray +": "+numeros[posArray]);
		}
		
		
	}
}

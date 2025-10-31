/*
 * autor: Antonio Villalba Gordillo
 * fecha:29/10/2025
 * un programa que pide 5 valores y hace una operacion matematica, calculo del peso, el numero de vueltas que se le puede dar algo y el area del un circulo
 */
package Ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {
	public static void main (String args[]) {
		Scanner entradaTeclado = new Scanner(System.in);
		
		
		//DECLARACION DE VARIABLES
		final double PI=Math.PI;
		final double G=9.8;
		
		double x=0;
		double resX;
		
		int kilos=0;
		double fuerzaPeso;
		
		int segundos=0;
		double hercios=0;
		int numeroVueltas;
		
		double radio=0;
		double areaCirculo;
		
		
		//RECOJEMOS EL VALOR DE LAS VARIABLES
		System.out.println("CALCULO DE EXPRESIONES FISICAS/MATEMATICAS");
		System.out.println("------------------------------------------");
		
		System.out.println("introduce el valor de x");
		x=entradaTeclado.nextDouble();
		System.out.println("introduce la masa (kg)");
		kilos=entradaTeclado.nextInt();
		System.out.println("introduce el tiempo (s)");
		segundos=entradaTeclado.nextInt();
		System.out.println("introduce la frecuencia (hz)");
		hercios=entradaTeclado.nextDouble();
		System.out.println("introduce el radio (m)");
		radio=entradaTeclado.nextDouble();
		
		//CALCULO DE LAS VARIABLES
		//operacion matematica
		resX=(double)(x+(x/4))/(6-(x/2));
		//fuerza peso
		fuerzaPeso=kilos*G;
		//numero de vueltas completas
		numeroVueltas=(int)Math.floor(hercios*segundos);
		//area de un circulo
		areaCirculo=PI*Math.pow(radio,2);
		
		
		//RESULTADOS
		
		System.out.println("RESULTADOS");
		System.out.println("----------");
		
		System.out.println("OPERACION: "+resX);
		
		System.out.println("FUERZA PESO: "+fuerzaPeso);
		
		System.out.println("NUMERO VUELTAS: "+numeroVueltas);
		
		System.out.println("AREA CIRCULO: "+areaCirculo);
		
		entradaTeclado.close();
	}
}

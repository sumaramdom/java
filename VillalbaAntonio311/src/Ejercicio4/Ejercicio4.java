/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * un array bidimensional alumnos*notas cuales resultados se pedira por teclado, ademas se la nota maxima, la minima y la media de cada alumno
 */
package Ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {
	public static void main (String args[]) {
		Scanner entradaTeclado = new Scanner(System.in);
		final int ALUMNOS=4;
		final int RESULT=5;
		double[][] notas = new double[ALUMNOS][RESULT];
		double notaMax=0;
		double notaMin=999999;
		double notaMed=0;
	
		//creacion de tabla
		for(int i=0;i<ALUMNOS;i++) {
			for(int j=0;j<RESULT;j++) {
				System.out.println("indique nota "+(j+1)+" de alumno "+(i+1));
				notas[i][j]=entradaTeclado.nextDouble();
			
			}
		}
		//resultado
		for(int i=0;i<ALUMNOS;i++) {
			for(int j=0;j<RESULT;j++) {
				//System.out.println("nota"+(j+1)+" del alumno "+(1+i)+" = "+notas[i][j]); //debug
				//parte nota media
				notaMed=notas[i][j]+notaMed;
				//parte nota maxima
				if (notaMax<notas[i][j]) {
					notaMax=notas[i][j];
				}
				//parte nota minima
				if (notaMin>notas[i][j]) {
					notaMin=notas[i][j];
				}
				
			}
			System.out.println("nota media del alumno "+(1+i)+": "+(notaMed/RESULT));
			notaMed=0;
			System.out.println("nota maxima del alumno "+(1+i)+": "+(notaMax));
			notaMax=0;
			System.out.println("nota minima del alumno "+(1+i)+": "+(notaMin));
			notaMin=999999;
		}
		
		
		entradaTeclado.close();
	}

}

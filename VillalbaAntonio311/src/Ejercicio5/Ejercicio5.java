/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * un programa que el usuario pondra si es hombre o mujer y poner su salario, ademas se guardara en una sola matriz, por ultimo se mostrara todo en pantalla
 */
package Ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {
	public static void main (String args[]) {
		Scanner entradaTeclado = new Scanner(System.in);

		
		int cantPers;
		
	
		System.out.println("indique cantidad de personas");
		cantPers=entradaTeclado.nextInt();
		
		double[][] empleados = new double[2][cantPers];

		
		//creacion de tabla
		for(int i=0;i<cantPers;i++) {
			
				System.out.println("indique sueldo de trabajador "+(i+1));
				empleados[0][i]=entradaTeclado.nextDouble();
				System.out.println("indique si el trabajador "+(i+1)+" es hombre (0) o mujer (1)");
				empleados[1][i]=entradaTeclado.nextDouble();
			
		}
		for (int i=0;i<cantPers;i++) {
			System.out.print("empleado "+(i+1)+"\t"+empleados[0][i]+"€\t");
			if (empleados[1][i]==0) {
				System.out.print("hombre");
			}else if(empleados[1][i]==1) {
				System.out.print("mujer");
			}else {
				System.out.print("no especificado");
			}
			System.out.println();
		}
		
		
		entradaTeclado.close();
	}
}

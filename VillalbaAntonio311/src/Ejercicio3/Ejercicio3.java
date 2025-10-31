/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * un array bidimensional x*y (se pedira por teclado) con el resultado de "x" multiplicado por "y", ademas se mostraran cuales son mayores, menores e iguales a 0
 */
package Ejercicio3;
import java.util.Scanner;


public class Ejercicio3 {
	public static void main (String args[]) {
		Scanner entradaTeclado = new Scanner(System.in);
		int num1;
		int num2;
		//creacion
		System.out.println("indique numero 1");
		num1=entradaTeclado.nextInt();
		System.out.println("indique numero 2");
		num2=entradaTeclado.nextInt();
		
		int[][] numero = new int[num1][num2];
	
		//posicionado
		for(int i=0;i<num1;i++) {
			for(int j=0;j<num2;j++) {
				System.out.println("indique numero "+(i)+", "+j);
				numero[i][j]=entradaTeclado.nextInt();
			
			}
		}
		//reconocimiento
		for(int i=0;i<num1;i++) {
			for(int j=0;j<num2;j++) {
				System.out.println("posicion "+(i)+","+(j)+": "+numero[i][j]);
				
			}
		}
		//resultado
		int inferiores=0;
		int superiores=0;
		int iguales=0;
		for(int i=0;i<num1;i++) {
			for(int j=0;j<num2;j++) {
				if (numero[i][j]>0) {
					superiores++;
				}
				else if (numero[i][j]<0) {
					inferiores++;
				}
				else {
					iguales++;
				}
				
				
			}
			
		}
		System.out.println("numeros superiores a 0: "+superiores);
		System.out.println("numeros inferiores a 0: "+inferiores);
		System.out.println("numeros iguales a 0: "+iguales);
		entradaTeclado.close();
	}
}

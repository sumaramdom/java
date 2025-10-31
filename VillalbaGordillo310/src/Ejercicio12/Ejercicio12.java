/*
 * autor: Antonio Villalba Gordillo
 * fecha:21/10/25
 * esta clase tiene un menu con diferentes opciones relacionadas con un array de 10 numeros enteros
 */
package Ejercicio12;

import java.util.Scanner;

public class Ejercicio12 {
	
	public static void main (String args[]) {
			
		Scanner entradaTeclado = new Scanner(System.in);
		final int TOTAL =10;
		int[] numeros = new int[TOTAL];
		String menu="";
		char menuFix;
		int valor;
		int posicion;
		
		
		
		for (int i=0;i<TOTAL;i++) {
			numeros[i]=(int)(Math.random()*10)+1;
			
		}
		
		do {
			
			System.out.println("(a. mostrar valores)");
			System.out.println("(b. introducir valor)");
			System.out.println("(c. salir)");
			menu=entradaTeclado.nextLine();
			
				menuFix=menu.charAt(0);
			
			
				
			switch (menuFix) {
			case 'a':
				
			
				System.out.println("mostrando valores"); 
				for (int i=0;i<TOTAL;i++) {
					System.out.println(numeros[i]);
				}
					
			break;
			case 'b':
				System.out.println("indique el valor");
				valor=entradaTeclado.nextInt();
				System.out.println("ahora indique la posicion");
				posicion=entradaTeclado.nextInt();
				entradaTeclado.nextLine();//para evitar el error tras pedir un numero y luego una letra
				
				numeros[posicion]=valor;
			case 'c':
				
				
				System.out.println("tenga buen dia"); 
				
					
			break;
			default:
				System.out.println("error, indique una letra correcta");
				break;
		}
					
		}while(menuFix!='c');
				
				
			
			

			entradaTeclado.close();
		}

}

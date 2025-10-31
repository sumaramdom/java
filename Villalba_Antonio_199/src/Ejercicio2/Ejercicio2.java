/*
 * autor: Antonio Villalba Gordillo
 * fecha:29/10/2025
 * un programa con un menu que calcula precios de un gym
 */
package Ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {
	public static void main (String args[]) {
		Scanner entradaTeclado = new Scanner(System.in);
		
		
		//DECLARACION DE VARIABLES
		final double FITNESS=10;
		final double YOGA=15;
		final double MUSCULACION=20;
		
		int menu =0;
		int menu2=0;
		double descuento=0;
		double iva=4;

		double pvp=0;
		
		
		//RECOJEMOS EL VALOR DE LAS VARIABLES
		System.out.println("EJERCICIO 2: GESTION DE UN GIMNASIO");
		System.out.println("-----------------------------------");
		
		System.out.println("TIPOS DE MATRICULAS: 1. FITTNES - 2. YOGA - 3. MUSCULACION");
		System.out.println("precio de la matricula tipo 1 (FITNESS): "+FITNESS);
		System.out.println("precio de la matricula tipo 2 (YOGA): "+YOGA);
		System.out.println("precio de la matricula tipo 3 (MUSCULACION): "+MUSCULACION);
		
		
		//CAJA DE MENU
		do {
			System.out.println("1. calcular PVP de cada matricula");
			System.out.println("2. aplicar oferta a un tipo de matricula (sin IVA)");
			System.out.println("3. calcular el improte total de matriculas realizadas (sin IVA)");
			System.out.println("4. salir");
			System.out.print("seleccione una oppcion: ");
			menu=entradaTeclado.nextInt();
			System.out.println();
			
			switch (menu) {
				case 1:
				
					
					System.out.print("ingrese el IVA para el tipo de matricula 1 (4 - 10- 21): ");
					iva=entradaTeclado.nextInt();
					pvp=YOGA+(YOGA*iva/100);
					System.out.print("el PVP de la acctividad de yoga es: "+pvp);
					System.out.println();
					System.out.println("ingrese el IVA para el tipo de matricula 2 (4 - 10- 21): ");
					iva=entradaTeclado.nextInt();
					pvp=FITNESS+(FITNESS*iva/100);
					System.out.println("el PVP de la acctividad de fitness es: "+pvp);
					System.out.println();
					
					System.out.print("ingrese el IVA para el tipo de matricula 3 (4 - 10- 21): ");
					iva=entradaTeclado.nextInt();
					pvp=MUSCULACION+(MUSCULACION*iva/100);
					System.out.println("el PVP de la acctividad de musculacion es: "+pvp);
					System.out.println();
					
					
					
					
						
						
					
					
					break;
				case 2:
					System.out.println("seleccione tipo de matricula (1. fitness, 2. yoga o 3. musculacion)");
					menu2=entradaTeclado.nextInt();
					System.out.println("(ingrese el % de descuento)");
					descuento=entradaTeclado.nextInt();
					
					switch (menu2){
					case 1:
						System.out.println("el precio final es de: "+(FITNESS-(FITNESS*descuento/100)));
						break;
						
					case 2:
						System.out.println("el precio final es de: "+(YOGA-(YOGA*descuento/100)));
						break;
						
					case 3:
						System.out.println("el precio final es de: "+(MUSCULACION-(MUSCULACION*descuento/100)));
						break;
						
					default:
						System.out.println("(no ha solicitado un numero correcto)");
						break;
					}
					
					
					
					break;
				case 3:
					System.out.println("NO TERMINADO");
					break;
				case 4:
					System.out.println("saliendo del programa...");
					break;
				default:
					System.out.println("opcion no valida. intente de nuevo");
					break;
		}
			
			System.out.println();
		} while (menu!=4);
		
		
		
		
		entradaTeclado.close();
	}

}

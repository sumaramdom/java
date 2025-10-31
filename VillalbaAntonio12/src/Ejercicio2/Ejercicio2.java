package Ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {
	public static void main (String args[])
	{
		Scanner entradaTeclado = new Scanner(System.in);
		String nombre;
		int anoFundacion;
		String nombreEstadio;
		String nombreCapi;
		
		
		System.out.println("indique el nombre del equipo");
		nombre = entradaTeclado.nextLine();
		System.out.println("indique el año de fundacion");
		anoFundacion = entradaTeclado.nextInt();
		entradaTeclado.nextLine();//esto es para que no se trabe tras colocar un numero
		System.out.println("indique el nombre del estadio");
		nombreEstadio = entradaTeclado.nextLine();
		System.out.println("indique el nombre del capitan");
		nombreCapi = entradaTeclado.nextLine();
		
		System.out.println("nombre del equipo: "+nombre);
		System.out.println("fundado en: "+anoFundacion);
		System.out.println("nombre del estadio: "+nombreEstadio);
		System.out.println("capitan: "+nombreCapi);
		entradaTeclado.close();
		
	}
}

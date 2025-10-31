package Ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {
	public static void main (String args[])
	{
		Scanner entradaTeclado = new Scanner(System.in);
		String nombre;
		String apellidos;
		String direccion;
		double altura;
		double peso;
		
		
		System.out.println("indique su nombre");
		nombre = entradaTeclado.nextLine();
		System.out.println("indique sus apellidos");
		apellidos = entradaTeclado.nextLine();
		System.out.println("indique su direccion");
		direccion = entradaTeclado.nextLine();
		System.out.println("indique su altura");
		altura = entradaTeclado.nextInt();
		System.out.println("indique su peso");
		peso = entradaTeclado.nextInt();
		
		System.out.println("nombre: "+nombre);
		System.out.println("apellidos: "+apellidos);
		System.out.println("direccion: "+direccion);
		System.out.println("altura: "+altura);
		System.out.println("peso: "+peso);
		entradaTeclado.close();
		
	}
}

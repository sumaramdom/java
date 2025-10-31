package Ejercicio4;

import java.util.Scanner;


public class Ejercicio4 {
	//los enumerados deven de estar dentro de la clase
	public enum Tipo {PEQUENA,MEDIANA,GRANDE,EXTRAGRANDE}
	public static void main (String args[]){
		Scanner entradaTeclado = new Scanner(System.in);

		Tipo pequena=Tipo.PEQUENA;
		Tipo mediana=Tipo.MEDIANA;
		Tipo grande=Tipo.GRANDE;
		Tipo xgrande=Tipo.EXTRAGRANDE;
		
		System.out.println(pequena+" es el pequeño");
		System.out.println(mediana+" es el mediano");
		System.out.println(grande+" es el grande");
		System.out.println(xgrande+" es el muy grande");
		
		entradaTeclado.close();
		
	}
}

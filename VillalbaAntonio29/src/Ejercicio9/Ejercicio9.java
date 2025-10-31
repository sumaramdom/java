package Ejercicio9;

public class Ejercicio9 {
	public static void main (String args[]) {
		int num=1;
		int contador;
		for (contador =1;contador <=10; contador++) {
			
			System.out.println(num);
			num=num+contador+1;//el +1 es porque el contador no se ha sumado aun
		}
		System.out.println(num);
		System.out.println("el total de la suma de los "+(contador-1)+" primeros numeros es: "+num);
		
		//aqui lo mismo, al terminar el buvle ahora hay que restarle la ultima vuelta del bucle
		
		
	}
}

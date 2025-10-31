package Ejercicio6;

public class Ejercicio6 {
public static void main (String args[])
	
	{
		double random=0;
		int countNeg=0;
		
		for (int contador =1;contador <=100; contador++) {
			random=Math.random()-0.5;
			System.out.println(random);
			if (random<0) {
				countNeg++;
				System.out.println("!");
			}
		}
		System.out.println("cantidad de numeros negativos: "+countNeg);
		
		
		
		
		
	}
}

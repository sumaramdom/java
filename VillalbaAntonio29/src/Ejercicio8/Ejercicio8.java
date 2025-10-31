package Ejercicio8;
import java.util.Scanner;

public class Ejercicio8 {
	public static void main (String args[]) {
		
		Scanner entradaTeclado = new Scanner(System.in);
		double contador=0;
		int countPos=0;
		int countNeg=0;
		
		do {
			System.out.println("coloque algun numero");
			contador = entradaTeclado.nextInt();
			if (contador>0) {
				countPos++;
			}
			else if (contador<0) {
				countNeg++;
			}
			else {
				System.out.println("resultados:");
			}
		}while(contador!=0);
		System.out.println("canridad de numeros positivos: "+countPos);
		System.out.println("canridad de numeros negativos: "+countNeg);
		
		
		entradaTeclado.close();
		
	}
}

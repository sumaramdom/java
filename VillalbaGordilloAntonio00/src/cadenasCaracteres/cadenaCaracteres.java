package cadenasCaracteres;
import java.util.Scanner;
public class cadenaCaracteres {
	public static void main(String[] args) {
		Scanner entradaTeclado = new Scanner(System.in);
				
		System.out.println("indique su nombre");
		String nombre=entradaTeclado.nextLine();
		
		int tamano =nombre.length();
		String prim;
		
		System.out.println("numero de caracteres: "+tamano);
		
		
		prim=nombre.substring(0,1);
		prim=prim.toUpperCase();
		nombre=nombre.substring(1,tamano);
		nombre=prim+nombre;
		System.out.println(nombre);
		
		
		entradaTeclado.close();
	}
}

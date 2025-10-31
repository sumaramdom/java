package cadenasCaracteres;

import java.util.Scanner;
// ten cuidado que tienes que importar esto para los patrones y para poder conmpararlo con matcher
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class expresionesRegulares {
	public static void main (String args[]) {
		
		Scanner entradaTeclado = new Scanner(System.in);
		String dni;
		Pattern patron= Pattern.compile("[0-9]{8}[A-Z]");
		
		
		

			System.out.println("indique el dni: ");
			dni=entradaTeclado.nextLine();
		

			
			Matcher texto =patron.matcher(dni);
			
			if (texto.matches()) {
				System.out.println("el dni es correcto");
			}else {
				System.out.println("el dni no es correcto");
			}
		
		
		
		
		entradaTeclado.close();
	}
}

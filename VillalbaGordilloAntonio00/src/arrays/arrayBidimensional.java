package arrays;

public class arrayBidimensional {
	
		public static void main (String []args) {
			int [][] temperatura;
			
			temperatura= new int[30][12];//[dias][meses]
			int ram=0;
			int diaM=0;
			int mesM=0;
			
			
			for(int dia=0;dia<temperatura.length;dia++) {//el .length te sirve para sacar el tamaño del array
				for (int mes=0;mes<12;mes++) {
					temperatura[dia][mes] =(int)(Math.random()*40);
					if(ram<temperatura[dia][mes]) {
						diaM=temperatura[dia][mes];
						
					}
					else if(ram>temperatura[dia][mes]){
						mesM=temperatura[dia][mes];
					}
					
				}
			}
			for(int mes=0;mes<12;mes++) {
				for(int dia=0;dia<temperatura.length;dia++) {
					System.out.print(temperatura[dia][mes]+"\t ");// el t ese es para hacer tabulaciones
				}
				System.out.println();
			}
			System.out.println("el dia "+(1+diaM)+" del mes "+(1+mesM)+" fue el mas caluroso");
			
		}
}
import java.util.Scanner;

pulic class hola{

	public static void main(String args[]){

		System.out.println("Hola, ¿Qué tal estás?");
		System.out.println("¿Cómo te llamas?");
		Scanner tec=new Scanner(System.in);
		String nombre=tec.nextLine().trim();
		while(nombre.isEmpty()){
			System.out.println("No se permite un nombre nulo, vuelve a escribirlo");
			String nombre=tec.nextLine();
		}
		System.out.println("Hola, "+nombre);
		tec.close()
		
	}
}

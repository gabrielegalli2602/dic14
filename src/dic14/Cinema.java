package dic14;
import java.util.Scanner;

public class Cinema {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		Botteghino mioBotteghino = new Botteghino(input);
		
		mioBotteghino.setSpettatori();
		mioBotteghino.popolaSala();
		mioBotteghino.mostraSala();
		System.out.println("Assegnati "+mioBotteghino.getSpettL()+ " a sinistra, "+mioBotteghino.getSpettC()+" al centro, "+mioBotteghino.getSpettR()+" a destra; totale "+mioBotteghino.getSpettatori()+" spettatori.");
		
		input.close();
		System.exit(0);
		
	}

}

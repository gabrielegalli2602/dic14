package dic14;
import java.util.Scanner;

public class Cinema {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		Botteghino mioBotteghino = new Botteghino(input);
		
		mioBotteghino.chiediSpettatori();
		mioBotteghino.popolaSala();
		mioBotteghino.mostraSala();
		
		System.out.println();
		System.out.println("Spettatori: "+mioBotteghino.getSpettatori()+", Capienza sala: "+mioBotteghino.getCapienza()+", Respinti: "+mioBotteghino.getRespinti());
		System.out.println("Assegnati "+mioBotteghino.getSpettL()+ " a sinistra, "+mioBotteghino.getSpettC()+" al centro, "+mioBotteghino.getSpettR()+" a destra; totale "+mioBotteghino.getSpettatori()+" spettatori.");
		
		input.close();
		System.exit(0);
		
	}

}

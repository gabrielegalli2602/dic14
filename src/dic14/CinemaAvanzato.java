package dic14;
import java.util.Scanner;

public class CinemaAvanzato {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		BotteghinoAvanzato mioBotteghino = new BotteghinoAvanzato(input);
		
		mioBotteghino.impostaSala();
		System.out.println();
		
		while(!mioBotteghino.salaPiena()) {
			System.out.println("Benvenuto/i nuovo cliente/i! La nostra sala ha capienza: "+mioBotteghino.getCapienza()+", al momento i posti disponibili sono: "+mioBotteghino.getDisponibili()+", al momento i posti occupati sono: "+mioBotteghino.getOccupati());
			if (!mioBotteghino.setBiglietti()) {
				break;
			}
			mioBotteghino.popolaSala();
			System.out.println();
			mioBotteghino.mostraSala();
			System.out.println();
			System.out.println("Assegnati "+mioBotteghino.getSpettL()+ " a sinistra, "+mioBotteghino.getSpettC()+" al centro, "+mioBotteghino.getSpettR()+" a destra.");
			System.out.println();
		}
		
		System.out.println("Vendita dei biglietti terminata per la sala.");
		
		input.close();
		System.exit(0);

	}

}

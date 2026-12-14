package dic14;
import java.util.Scanner;
import java.util.ArrayList;

public class Botteghino {
	
	private int spettatori;
	private Scanner inputBott;
	@SuppressWarnings("unchecked")
	private ArrayList<Integer>[] sala = new ArrayList[3];
	private int spettL;
	private int spettC;
	private int spettR;
	
	public Botteghino(Scanner input) {
		inputBott = input;
		for (int i = 0; i < sala.length; i++) {
			sala[i] = new ArrayList<>();
		}
	}
	
	public int getSpettL() {
		return spettL;
	}



	public int getSpettC() {
		return spettC;
	}



	public int getSpettR() {
		return spettR;
	}



	public int getSpettatori() {
		return spettatori;
	}

	public void setSpettatori() {
		System.out.println("Inserire un numero di spettatori totali, presenti in sala, [min:1 max:300]: ");
		spettatori = inputBott.nextInt();
		
		while (spettatori<1 || spettatori>300) {
			System.out.println("Numero di spettatori fornito al di fuori del range richiesto. Si prega di reinserire un numero valido:");
			spettatori = inputBott.nextInt();
		}
	}
	
	public void popolaSala() {
		for (int i=1; i<=spettatori; i++) {
			int riga = 2-i%3;
			sala[riga].add(i);
		}
	}
	
	public void mostraSala() {
		System.out.print("Zona sinistra: ");
		for (int l:sala[0]){
			System.out.print(l+" ");
		}
		spettL = sala[0].size();
		System.out.println();
		
		System.out.print("Zona centrale: ");
		for (int c:sala[1]){
			System.out.print(c+" ");
		}
		spettC = sala[1].size();
		System.out.println();
		
		System.out.print("Zona destra:   ");
		for (int r:sala[2]){
			System.out.print(r+" ");
		}
		spettR = sala[2].size();
		System.out.println();
			
	}

}

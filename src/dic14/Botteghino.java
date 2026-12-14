package dic14;
import java.util.Scanner;
import java.util.ArrayList;

public class Botteghino {
	
	private int spettatori, capienza=300, respinti, spettL, spettC, spettR;
	private Scanner inputBott;
	@SuppressWarnings("unchecked")
	private ArrayList<Integer>[] sala = new ArrayList[3];
	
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
	
	public int getCapienza() {
		return capienza;
	}
	
	public int getRespinti() {
		return respinti;
	}

	public int getSpettatori() {
		return spettatori;
	}
	
	private void setSpettatori() {
		if(spettatori>capienza) {
			respinti = spettatori-capienza;
			spettatori = capienza;
		}	else {
				respinti = 0;
			}
	}

	public void chiediSpettatori() {
		System.out.println("Inserire un numero di spettatori totali [min:1]: ");
		spettatori = inputBott.nextInt();
		
		while (spettatori<1) {
			System.out.println("Numero di spettatori fornito non valido. Si prega di reinserire un numero valido:");
			spettatori = inputBott.nextInt();
		}
		
		setSpettatori();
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

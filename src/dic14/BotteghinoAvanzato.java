package dic14;
import java.util.Scanner;
import java.util.ArrayList;

public class BotteghinoAvanzato {

	private int capienza, disponibili, occupati, biglietti, codiceBiglietto = 0, spettL, spettC, spettR;
	private static final int CAPIENZA_MIN = 3; //sala cinematografica meno capiente al mondo: Micro-sala da 3 posti (Milano)
	private static final int CAPIENZA_MAX = 2702; //sala cinematografica più capiente al mondo: Le Grand Rex – Grande Salle (Parigi)
	private static final int MIN_BIGLIETTI = 1, MAX_BIGLIETTI = 30;
	private Scanner inputBott;
	@SuppressWarnings("unchecked")
	private ArrayList<Integer>[] sala = new ArrayList[3];
	
	public BotteghinoAvanzato(Scanner input) {
		inputBott = input;
	}
	
	public boolean salaPiena() {
		if (disponibili == 0 && occupati == capienza) {
			return true;
		}
		return false;		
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
	
	private void setSala() {
		for (int i = 0; i < sala.length; i++) {
			sala[i] = new ArrayList<>();
		}
	}
	
	public int getDisponibili() {
		return disponibili;
	}
	
	private void setDisponibili() {
		disponibili -= biglietti;
	}
	
	public int getOccupati() {
		return occupati;
	}
	
	private void setOccupati() {
		occupati = capienza-disponibili;
	}
	
	public int getCapienza() {
		return capienza;
	}
	
	public void impostaSala() {
		System.out.print("Fornire la capienza massima della sala [min: 3 - max: 2702]: ");
		capienza = inputBott.nextInt();
		
		while(capienza<CAPIENZA_MIN || capienza>CAPIENZA_MAX) {
			System.out.print("Attenzione! Non è stato possibile creare la sala poichè il valore inserito non rientra nel range richiesto. Si prega di reimmettere un valore valido [min: 3 - max: 2702]: ");
			capienza = inputBott.nextInt();
		}
		
		setSala();
		disponibili = capienza;
		occupati = 0;
	}
	
	private boolean checkAcquisto() {
		if (biglietti>disponibili) {
			return false;
		}
		return true;
	}
	
	public boolean setBiglietti() {
		System.out.print("Inserire la quantità di biglietti da acquistare per nucleo familiare/comitiva [min: 1 - max: 30] (inserire 0 per uscire dalla vendita): ");
		biglietti = inputBott.nextInt();
		
		if (biglietti==0) {
			return false;
		}
		
		while(biglietti != 0 && (biglietti<MIN_BIGLIETTI || biglietti>MAX_BIGLIETTI)) {
			System.out.print("Attenzione! Il numero di biglietti che si sta tentando di acquistare non rientra nel range richiesto. Si prega di acquistarne una quantità valida [min: 1 - max: 30]: ");
			biglietti = inputBott.nextInt();
		}
		
		if (!checkAcquisto()) {
			System.out.print("Ci dispiace, ma la quantità di biglietti selezionata ("+biglietti+"), supera i posti disponibili in sala ("+disponibili+"). Pertanto i posti acquistabili sono [min: 1 - max: "+disponibili+"]: ");
			biglietti = inputBott.nextInt();
			while(biglietti<MIN_BIGLIETTI || biglietti>disponibili) {
				System.out.print("Attenzione! Ricordiamo che ora la quantità acquistabile è [min: 1 - max: "+disponibili+"]: ");
				biglietti = inputBott.nextInt();
			}
		}
		
		setDisponibili();
		setOccupati();
		return true;
	}
	
	public void popolaSala() {
		for (int i=1; i<=biglietti; i++) {
			codiceBiglietto++;
			int riga = 2-codiceBiglietto%3;
			sala[riga].add(codiceBiglietto);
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

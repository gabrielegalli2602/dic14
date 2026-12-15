package dic14;

import java.util.ArrayList;
import java.util.Scanner;

public class BotteghinoNascosto {
	
	private int capienza, disponibili, occupati, biglietti, codiceBiglietto = 0, spettL, spettC, spettR;
	private static final int CAPIENZA_MIN = 3; //sala cinematografica meno capiente al mondo: Micro-sala da 3 posti (Milano)
	private static final int CAPIENZA_MAX = 2702; //sala cinematografica più capiente al mondo: Le Grand Rex – Grande Salle (Parigi)
	private static final int MIN_BIGLIETTI = 1, MAX_BIGLIETTI = 30;
	private Scanner inputBott;
	@SuppressWarnings("unchecked")
	private ArrayList<Integer>[] salaBiglietti = new ArrayList[3];
	private String[][] salaSpettatori;
	private static final String occupato = "(^-^)", disponibile = " |_| ", inesistente = " --- ";
	
	public BotteghinoNascosto(Scanner input) {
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
	
	private void setSalaBiglietti() {
		for (int i = 0; i < salaBiglietti.length; i++) {
			salaBiglietti[i] = new ArrayList<>();
		}
	}
	
	private void setSalaSpettatori() {
		salaSpettatori = new String[3][(int)Math.ceil(capienza/3.0)];
		
		int[] dimensioniRighe = new int[3];
		for (int biglietto = 1; biglietto <= capienza; biglietto++) {
	        dimensioniRighe[indiceRiga(biglietto)]++;
	    }
		
		
		for (int i=0; i<salaSpettatori.length; i++) {
			for(int j=0; j<salaSpettatori[i].length; j++) {
				if(j<dimensioniRighe[i]) {
					salaSpettatori[i][j] = disponibile;	
				}	else {
						salaSpettatori[i][j] = inesistente;
					}	
			}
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
	
	private int indiceRiga(int valore) {
	    return 2-valore%3;
	}
	
	public void impostaSala() {
		System.out.print("Fornire la capienza massima della sala [min: 3 - max: 2702]: ");
		capienza = inputBott.nextInt();
		
		while(capienza<CAPIENZA_MIN || capienza>CAPIENZA_MAX) {
			System.out.print("Attenzione! Non è stato possibile creare la sala poichè il valore inserito non rientra nel range richiesto. Si prega di reimmettere un valore valido [min: 3 - max: 2702]: ");
			capienza = inputBott.nextInt();
		}
		
		setSalaBiglietti();
		setSalaSpettatori();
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
	
	public void popolaSalaBiglietti() {
		for (int i = 1; i <= biglietti; i++) {
			codiceBiglietto++;
			int riga = indiceRiga(codiceBiglietto);
			salaBiglietti[riga].add(codiceBiglietto);
			int colonna = salaBiglietti[riga].size() - 1;
			salaSpettatori[riga][colonna] = occupato;
		}
	}
	
	public void salaSpettatori() {
		System.out.print("Zona sinistra: ");
		for (int i=0; i<salaSpettatori[0].length; i++){
			System.out.print(salaSpettatori[0][i]+" ");
		}
		System.out.println();
		
		System.out.print("Zona centrale: ");
		for (int i=0; i<salaSpettatori[1].length; i++){
			System.out.print(salaSpettatori[1][i]+" ");
		}
		System.out.println();
		
		System.out.print("Zona destra:   ");
		for (int i=0; i<salaSpettatori[2].length; i++){
			System.out.print(salaSpettatori[2][i]+" ");
		}
		System.out.println();	
	}
	
	public void salaBiglietti() {
		System.out.print("Zona sinistra: ");
		for (int l:salaBiglietti[0]){
			System.out.print(l+" ");
		}
		spettL = salaBiglietti[0].size();
		System.out.println();
		
		System.out.print("Zona centrale: ");
		for (int c:salaBiglietti[1]){
			System.out.print(c+" ");
		}
		spettC = salaBiglietti[1].size();
		System.out.println();
		
		System.out.print("Zona destra:   ");
		for (int r:salaBiglietti[2]){
			System.out.print(r+" ");
		}
		spettR = salaBiglietti[2].size();
		System.out.println();			
	}

}

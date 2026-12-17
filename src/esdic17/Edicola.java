package esdic17;

import java.util.ArrayList;
import java.util.Scanner;

public class Edicola {

	public static void main(String[] args) {
		ArrayList<Pubblicazione> listaPeriodici = new ArrayList<>();
		
		Scanner inputTesti = new Scanner(System.in);
		Scanner inputNumeri = new Scanner(System.in);
		
		String continua;
		
		do {
			System.out.print("Vuoi inserire un'altra pubblicazione? (S/N) oppure digita stop per terminare ");
			continua = inputTesti.nextLine();
			if (continua.equals("S")) {
				
				Pubblicazione miaPubblicazione = new Pubblicazione();
				
				System.out.print("Inserisci il nome della pubblicazione (almeno 3 caratteri): "); // le regole vanno presentate sempre prima dell'input
				miaPubblicazione.setNome(inputTesti.nextLine());
				
				
				System.out.print("Inserisci il numero delle copie ricevute (maggiore di 0): ");
				miaPubblicazione.setCopieRicevute(inputNumeri.nextInt());
						
				System.out.print("Inserisci il prezzo unitario (almeno 1,0 decimali con la virgola): ");
				miaPubblicazione.setPrezzo(inputNumeri.nextDouble());
						
				System.out.print("Inserisci la percentuale dell'aggio su questo titolo (almeno di 5, massimo di 20): ");
				miaPubblicazione.setAggio(inputNumeri.nextDouble());
				
				System.out.print("Inserisci il numero delle copie vendute (devono essere tra 0 e il numero di copie ricevute): ");
				miaPubblicazione.setCopieVendute(inputNumeri.nextInt());
				
				listaPeriodici.add(miaPubblicazione);
				
			} else if (continua.equals("N") || continua.equals("stop")) {
				System.out.println("\n---- RIEPILOGO GIORNALIERO EDICOLA ----");
				double guadagnoComplessivo = 0.0;
				
				for (Pubblicazione miaPubblicazione : listaPeriodici) {
					miaPubblicazione.stampaRiepilogoSingolo();
					guadagnoComplessivo += miaPubblicazione.getGuadagnoNetto();
				}
				
				System.out.println("Guadagno netto complessivo: " + (Math.round(100 * guadagnoComplessivo)) / 100.0 + "€.");
				
				
			} else {
				System.out.println("Scelta inserita non valida. Digita S per continuare, oppure N o stop per terminare.");
				System.out.print("Vuoi inserire un'altra pubblicazione? ");
				continua = inputTesti.nextLine();
			}
			
		} while (continua.equals("S"));
		
		

		inputTesti.close();
		inputNumeri.close();
		System.exit(0);

	}

}


/*public void stampaLista() {
		System.out.println("\n---- Elenco pubblicazioni ----");
		for (int i = 0; i < listaPubblicazioni.size(); i++) {
			System.out.println("* " + listaPubblicazioni.get(i));
		}
	}
 * 
 */

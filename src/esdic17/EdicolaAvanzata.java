package esdic17;

import java.util.ArrayList;
import java.util.Scanner;

public class EdicolaAvanzata {

	public static void main(String[] args) {
		ArrayList<Pubblicazione> listaPeriodici = new ArrayList<>();
		
		Scanner inputTesti = new Scanner(System.in);
		Scanner inputNumeri = new Scanner(System.in);
		
		int scelta;
		
		do {
			System.out.println("\n---- GESTIONE EDICOLA ----");
			System.out.println("\n1. Inserisci nuova pubblicazione");
			System.out.println("2. Mostra elenco pubblicazioni");
			System.out.println("3. Modifica pubblicazione già esistente");
			System.out.println("4. Rimuovi pubblicazione");
			System.out.println("5. Riepilogo giornaliero e guadagno");
			System.out.println("0. Esci");
			System.out.println("\nScelta: ");
			
			scelta = inputNumeri.nextInt();
			
			switch (scelta) {
			
				case 1: // inserimento nuova pubblicazione
					
					Pubblicazione nuovaPub = new Pubblicazione();
					
					System.out.print("\nInserisci il nome della pubblicazione (almeno 3 caratteri): ");
					nuovaPub.setNome(inputTesti.nextLine());
					
					
					System.out.print("Inserisci il numero delle copie ricevute (maggiore di 0): ");
					nuovaPub.setCopieRicevute(inputNumeri.nextInt());
							
					System.out.print("Inserisci il prezzo unitario (almeno 1,0 decimali con la virgola): ");
					nuovaPub.setPrezzo(inputNumeri.nextDouble());
							
					System.out.print("Inserisci la percentuale dell'aggio su questo titolo (almeno 5, massimo 20): ");
					nuovaPub.setAggio(inputNumeri.nextDouble());
					
					System.out.print("Inserisci il numero delle copie vendute (devono essere tra 0 e il numero di copie ricevute): ");
					nuovaPub.setCopieVendute(inputNumeri.nextInt());
					
					listaPeriodici.add(nuovaPub);
					System.out.println("\nPubblicazione inserita correttamente.");
					
					break;
				
				case 2: // vedere elenco pubblicazione
					
					stampaElenco(listaPeriodici);
					
					break;
					
				case 3: // modificare pubblicazione già esistente
					
					stampaElenco(listaPeriodici);
					int idxModifica = scegliIndice(listaPeriodici, inputNumeri);
					if (idxModifica == -1) break;
					
					Pubblicazione modPub = listaPeriodici.get(idxModifica);
					modificaPubblicazione(modPub, inputTesti, inputNumeri);
					
					break;
				
				case 4: // rimuovere pubblicazione già esistente
					
					stampaElenco(listaPeriodici);
					int idxRimuovi = scegliIndice(listaPeriodici, inputNumeri);
					if (idxRimuovi == -1) break;

					System.out.print("\nConfermi rimozione di \"" + listaPeriodici.get(idxRimuovi).getNome() + "\"? (S/N): ");
					String conferma = inputTesti.nextLine();
					if (conferma.equalsIgnoreCase("S")) {
						listaPeriodici.remove(idxRimuovi);
						System.out.println("Pubblicazione rimossa correttamente.");
					} else {
						System.out.println("Rimozione annullata.");
					}
					
					break;
					
				case 5:
					
					System.out.println("\n---- RIEPILOGO GIORNALIERO EDICOLA ----");
					double guadagnoComplessivo = 0.0;
					
					for (Pubblicazione miaPubblicazione : listaPeriodici) {
						miaPubblicazione.stampaRiepilogoSingolo();
						guadagnoComplessivo += miaPubblicazione.getGuadagnoNetto();
					}
					
					System.out.println("------------------------------------");
					System.out.println("Guadagno netto complessivo: " + (Math.round(100 * guadagnoComplessivo)) / 100.0 + "€.");
					
					break;
				
				case 0:
					
					System.out.println("\nChiusura programma...");
					
					break;
					
				default:
					
					System.out.println("\nScelta non valida.");	
			}
			
		} while (scelta != 0);
		
	}	
	
	private static void stampaElenco(ArrayList<Pubblicazione> lista) {
		System.out.println("\n---- ELENCO PUBBLICAZIONI ----");
		for (int i = 0; i < lista.size(); i++) {
			Pubblicazione miaPubblicazione = lista.get(i);
			System.out.println("\n" + (i + 1) + ") " + miaPubblicazione.getNome());
			System.out.println("| Copie ricevute: " + miaPubblicazione.getCopieRicevute());
			System.out.println("| Copie vendute: " + miaPubblicazione.getCopieVendute());
			System.out.println("| Copie rese: " + miaPubblicazione.getCopieRese());
			System.out.println("| Prezzo: " + miaPubblicazione.getPrezzo() + "€");
			System.out.println("| Aggio: " + miaPubblicazione.getAggio() + "%");
		}
	}
	
	private static int scegliIndice(ArrayList<Pubblicazione> lista, Scanner inputNumeri) {
		System.out.print("\nInserisci il numero della pubblicazione (0 per annullare): ");
		int num = inputNumeri.nextInt();
		if (num == 0) return -1;
		if (num < 1 || num > lista.size()) {
			System.out.println("Numero non valido.");
			return -1;
		}
		return num - 1;
	}

	private static void modificaPubblicazione(Pubblicazione p, Scanner inputTesti, Scanner inputNumeri) {
		int campo;
		do {
			System.out.println("\nCosa vuoi modificare di \"" + p.getNome() + "\"?");
			System.out.println("1. Nome");
			System.out.println("2. Copie ricevute");
			System.out.println("3. Prezzo");
			System.out.println("4. Aggio %");
			System.out.println("5. Copie vendute");
			System.out.println("0. Fine modifiche");
			System.out.print("Campo: ");
			campo = inputNumeri.nextInt();

			switch (campo) {
				case 1:
					System.out.print("Nuovo nome: ");
					p.setNome(inputTesti.nextLine());
					break;
				
				case 2:
					System.out.print("Nuove copie ricevute: ");
					int nuoveRic = inputNumeri.nextInt();
					p.setCopieRicevute(nuoveRic);
					if (p.getCopieVendute() > nuoveRic) {
						System.out.println("Attenzione: le copie vendute superavano le nuove copie ricevute. Aggiornale:");
						p.setCopieVendute(nuoveRic);
					}
					break;
				
				case 3:
					System.out.print("Nuovo prezzo: ");
					p.setPrezzo(inputNumeri.nextInt());
					break;
					
				case 4:
					System.out.print("Nuovo aggio %: ");
					p.setAggio(inputNumeri.nextDouble());
					break;
					
				case 5:
					System.out.print("Nuove copie vendute (0 - " + p.getCopieRicevute() + "): ");
					p.setCopieVendute(inputNumeri.nextInt());
					break;
					
				case 0:
					System.out.println("Modifiche salvate.");
					break;
					
				default:
					System.out.println("Campo non valido.");
			}
		} while (campo != 0);
	}
}


/* private static void stampaTitoli(ArrayList<Pubblicazione> lista) {
	System.out.println("\n---- ELENCO PUBBLICAZIONI ----");
	for (int i = 0; i < lista.size(); i++) {
		Pubblicazione miaPubblicazione = lista.get(i);
		System.out.println("\n" + (i + 1) + ") " + miaPubblicazione.getNome());
	}
} */

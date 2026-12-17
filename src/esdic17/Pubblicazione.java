package esdic17;

import java.util.Scanner;

public class Pubblicazione {
	private String nome;
	private int copieRicevute;
	private int copieVendute;
	private double prezzo;
	private double aggio;
	
	
	Scanner inputTesti = new Scanner(System.in);
	Scanner inputNumeri = new Scanner(System.in);
	
	// ----------------------------------------------------
	
	public void setNome(String nome) {
		// regola: minimo 10 caratteri
		boolean ancora = true;
		
		do {
			if (nome.length() > 5) {
				this.nome = nome;
				ancora = false;
			} else {
				System.out.println("Il nome deve avere almeno 5 caratteri.");
				System.out.print("Inserisci il nome della pubblicazione: ");
				nome = inputTesti.nextLine();
			}
		} while (ancora);
		
		
	}
	
	public String getNome() {
		return nome;
	}
	
	// ----------------------------------------------------
	
	public void setCopieRicevute(int copieRicevute) {
		// regola: le copie ricevute non possono essere un numero <= 0
		boolean ancora = true;
		do {
			if (copieRicevute > 0) {
				this.copieRicevute = copieRicevute;
				ancora = false;
			} else {
				System.out.println("Le copie ricevute non possono essere un numero <= 0.");
				System.out.print("Inserisci il numero di copie ricevute: ");
				copieRicevute = inputNumeri.nextInt();
			}
		} while (ancora);
	}
	
	public int getCopieRicevute() {
		return copieRicevute;
	}
	
	// ----------------------------------------------------
	
	public void setPrezzo(double prezzo) {
		// regola: prezzo di almeno 1.0
		boolean ancora = true;
		
		do {
			if (prezzo >= 1) {
				this.prezzo = prezzo;
				ancora = false;
			} else {
				System.out.println("I prezzi devono essere di almeno 1,0€.");
				System.out.print("Inserisci il prezzo: ");
				prezzo = inputNumeri.nextDouble();
			}
		} while (ancora);
	}
	
	public double getPrezzo() {
		return prezzo;
	}
	
	// ----------------------------------------------------
	
	public void setAggio(double aggio) {
		// regola: l'aggio deve essere almeno il 5% e al massimo il 20% di guadagno
		boolean ancora = true;
		
		do {
			if (aggio >= 5 && aggio <= 20) {
				this.aggio = aggio;
				ancora = false;
			} else {
				System.out.println("La percentuale dell'aggio deve essere tra il 5% e il 20% di guadagno.");
				System.out.print("Inserisci la percentuale di aggio: ");
				aggio = inputNumeri.nextDouble();
			}
		} while (ancora);
	}
	
	public double getAggio() {
		return aggio;
	}
	
	// ----------------------------------------------------
	
	public void setCopieVendute(int copieVendute) {
		// regola: le copie vendute non possono essere un valore negativo
		boolean ancora = true;
		do {
			if (copieVendute >= 0 && copieVendute <= getCopieRicevute()) {
				this.copieVendute = copieVendute;
				ancora = false;
			} else {
				System.out.println("Le copie vendute devono essere tra 0 e " + this.copieRicevute + ".");
				System.out.print("Inserisci il numero di copie vendute: ");
				copieVendute = inputNumeri.nextInt();
			}
		} while (ancora);
	}
	
	public int getCopieVendute() {
		return copieVendute;
	}
	
	// ----------------------------------------------------
	
	public int getCopieRese() {
		return getCopieRicevute() - getCopieVendute();
	}
	
	public double getGuadagnoNetto() {
		return getCopieVendute() * prezzo * (aggio / 100);
	}
	
	public void stampaRiepilogoSingolo() {
		System.out.println("Nome della pubblicazione: " + getNome());
		System.out.println("Copie ricevute: " + getCopieRicevute());
		System.out.println("Prezzo: " + getPrezzo());
		System.out.println("Aggio: " + getAggio() + "%");
		System.out.println("Copie vendute: " + getCopieVendute());
		System.out.println("Copie rese: " + getCopieRese());
		System.out.println("Guadagno netto: " + getGuadagnoNetto() + "€");
	}
	
}



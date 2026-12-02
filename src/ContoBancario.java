public class ContoBancario {
	// variabili globali (campi) del conto
	public String correntista = "";
	public double saldo = 0.0;
	public double importo = 0.0; // importo del versamento o del prelievo
	public int tassoInteresse = 0; // percentuale di interesse

	// metodo che stampa il saldo iniziale
	public void mostraSaldoIniziale() {
		System.out.println("Correntista: " + correntista);
		System.out.println("Saldo iniziale: " + saldo + " euro");
	}

	// metodo per il versamento
	public void versa() {
		saldo = saldo + importo;
		System.out.println("Versamento: " + importo + " euro");
		System.out.println("Saldo aggiornato: " + saldo + " euro");
	}

	// metodo per il prelievo: controlla che i soldi bastino
	public void preleva() {
		if (importo > saldo) {
			System.out.println("Prelievo di " + importo + " euro non possibile: saldo insufficiente!");
		} else {
			saldo = saldo - importo;
			System.out.println("Prelievo: " + importo + " euro");
			System.out.println("Saldo aggiornato: " + saldo + " euro");
		}
	}

	// metodo per calcolare l'interesse
	public void calcolaInteresse() {
		saldo = saldo + (saldo * tassoInteresse / 100);
		System.out.println("Saldo con interesse del " + tassoInteresse + "%: " + saldo + " euro");
	}

} // fine della classe
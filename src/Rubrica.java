public class Rubrica {
	// variabili globali (campi) della rubrica
	public StringBuilder nomeCognome = new StringBuilder(8); // capacità iniziale 8
	public StringBuilder telefono = new StringBuilder(); // nessuna capacità iniziale

	// metodo che stampa il contatto
	public void mostraContatto() {
		telefono.insert(3, "-"); // trattino dopo la 3a cifra
		telefono.insert(7, "-"); // trattino dopo la 6a cifra (il primo trattino sposta tutto di 1)
		System.out.println("Nome: " + nomeCognome);
		System.out.println("Capacità dell'oggetto: " + nomeCognome.capacity());
		System.out.println("Il numero di telefono e': " + telefono);
	} // fine del metodo

} // fine della classe
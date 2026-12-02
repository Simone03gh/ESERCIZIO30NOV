public class ContoBancarioTest {

	public static void main(String[] args) {
		// primo correntista
		ContoBancario conto1 = new ContoBancario(); // creo l'oggetto conto1
		conto1.correntista = "Mario Rossi";
		conto1.saldo = 1000.0;
		conto1.mostraSaldoIniziale();
		conto1.importo = 500.0;
		conto1.versa();
		conto1.importo = 200.0;
		conto1.preleva();
		conto1.tassoInteresse = 3;
		conto1.calcolaInteresse();

		System.out.println(); // riga vuota

		// secondo correntista: operazioni diverse e in ordine diverso
		ContoBancario conto2 = new ContoBancario(); // creo l'oggetto conto2
		conto2.correntista = "Lucia Bianchi";
		conto2.saldo = 300.0;
		conto2.mostraSaldoIniziale();
		conto2.importo = 400.0;
		conto2.preleva(); // troppo alto: messaggio di errore
		conto2.importo = 150.0;
		conto2.versa();
	}
}
public class RubricaTest {

	public static void main(String[] args) {
		Rubrica miaRubrica = new Rubrica(); // creo l'oggetto miaRubrica
		// inserimento di nome, cognome e telefono con append()
		miaRubrica.nomeCognome.append("Francesco");
		miaRubrica.nomeCognome.append(" ");
		miaRubrica.nomeCognome.append("Rizzo");
		miaRubrica.telefono.append("3470001111"); // 10 cifre
		miaRubrica.mostraContatto(); // invoco il metodo che stampa il contatto
	}
}
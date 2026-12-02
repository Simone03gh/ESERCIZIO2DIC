public class Clock {

	public int currentTime = 0;

	public void displayPartOfDay() {
		if (currentTime < 0 || currentTime > 23) {
			System.out.println("Errore: orario inesistente! Inserisci un'ora da 0 a 23.");
		} else if (currentTime >= 6 && currentTime <= 11) {
			System.out.println("Mattina");
		} else if (currentTime >= 12 && currentTime <= 17) {
			System.out.println("Pomeriggio");
		} else if (currentTime >= 18 && currentTime <= 22) {
			System.out.println("Sera");
		} else {
			System.out.println("Notte");
		}
	}
}

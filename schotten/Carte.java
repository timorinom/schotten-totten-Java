package schotten;

public class Carte {
	private boolean isTactique;
	
	public Carte(boolean isTactique) {
		this.isTactique=isTactique;
	}
	
	public boolean getIsTactique() {
		return this.isTactique;
	}	
	// Je ne met pas de setter car on ne peut pas modifier in game si une carte est tactique ou non.
	
	
	public void afficherCarte() {
		System.out.println("Cette fonction ne devrait pas s'afficher !");
	}
}


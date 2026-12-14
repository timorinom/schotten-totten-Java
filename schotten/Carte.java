package schotten;

import java.io.*;

public class Carte implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private boolean isTactique;
	
	public Carte(boolean isTactique) {
		this.isTactique=isTactique;
	}
	
	public boolean getIsTactique() {
		return this.isTactique;
	}	
	// Je ne met pas de setter car on ne peut pas modifier in game si une carte est tactique ou non.
	
	
	public void afficherCarte() {
		System.out.println("Cette fonction ne devrait pas s'afficher et devrait être override!");
	}
	
	public boolean canBePlayed(Joueur j) {
		if(Frontiere.hasPlaceInBorneSomewhere(j.getJoueur1or2())) return true;
		return false;
	}
}


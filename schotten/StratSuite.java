package schotten;

import java.util.*;

public class StratSuite implements Strategie {
	public Carte choisirCarte(Joueur j) {
		ArrayList<Carte> main = j.getMain();
		for (Carte carte : main) {
			//carte.ordinal() erreur ici et je sais ce que t'as voulu dire
		}
		return null;
	}
	
	
	
	public Borne choisirBorne(Joueur j, Carte carte) {
		return null;
	}
	
	public boolean choisirPiocheClan(Joueur j) {
		return false;
	}
}

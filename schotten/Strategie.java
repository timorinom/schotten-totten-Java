package schotten;

import java.io.*;

public interface Strategie extends Serializable{
	Carte choisirCarte(Joueur j);
	Borne choisirBorne(Joueur j, Carte carte); //choisie la borne en fonction de la carte
	boolean choisirPiocheClan(Joueur j); //choisie la pioche, true pour piocheClan, false pour piocheTactique
	String getNom();
	
}

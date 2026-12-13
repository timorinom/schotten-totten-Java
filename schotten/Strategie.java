package schotten;

public interface Strategie {
	Carte choisirCarte(Joueur j);
	Borne choisirBorne(Joueur j, Carte carte); //choisie la borne en fonction de la carte
	boolean choisirPiocheClan(Joueur j); //choisie la pioche, true pour piocheClan, false pour piocheTactique
	String getNom();
}

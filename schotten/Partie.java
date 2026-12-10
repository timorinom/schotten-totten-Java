package schotten;

import java.util.*;

public class Partie {
	private ArrayList<Carte> extensions;
	private Pioche pioche;
	private ArrayList<Joueur> joueurs;
	private static boolean withTactique;
	private boolean withVariante;
	public static Scanner scanner = new Scanner(System.in);
	
	public Partie(boolean withVariante) {
		this.withVariante = withVariante;
		this.joueurs = new ArrayList<Joueur>();
		this.pioche= new Pioche();
	}
	
	public void addExtensions(Carte carte) {
		this.extensions.add(carte);
	}
	
	public void addJoueur(Joueur j) {
		this.joueurs.add(j);
	}
	
	public static boolean isPlayingWithTactique() {
		return withTactique;
	}
}

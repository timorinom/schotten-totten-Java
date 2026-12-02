package schotten;

public class Borne {
	private Carte[] listJoueur1;
	private Carte[] listJoueur2;
	private TactiqueEffetBorne[] listTactiqueEffetBorne;
	private boolean borneWon= false;
	
	public Borne() {
	}
	public void isWon(Joueur j) {
		///Gere lorsque la borne courante est gagnee (verifies qui gagne et tout en appelant priority
		/// 
		
		
		this.borneWon=true;
	}
	
	public int somme(Carte[] cartes) {
		return 0;
	}
	
	public boolean priority(Joueur j) {
		/*true si le joueur j a la priorite, false si le joueur opposant a la priorite*/
		/*Une personne a la priorite si ce n'est pas la derniere personne qui a pose la carte*/
		return true;
	}
	
	public boolean suite(Carte[] cartes) {
		return true;
	}
	public boolean couleur(Carte[] cartes) {
		return true;
	}
	public boolean brelan(Carte[] cartes) {
		return false;
	}
	public boolean isBorneFull() {
		return false;
	}
	
	
}

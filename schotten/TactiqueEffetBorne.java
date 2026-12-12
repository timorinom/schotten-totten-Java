package schotten;

public class TactiqueEffetBorne extends Carte {
	private boolean isColinMaillard;
	
	public TactiqueEffetBorne(boolean isColinMaillard) {
		super(true);
		this.isColinMaillard= isColinMaillard;	
	}
	
	public boolean getIsColinMaillard() {
		return this.isColinMaillard;
	}
	
	@Override
	public void afficherCarte() {
		if(this.isColinMaillard) System.out.print("[Colin-Maillard] ");
		else System.out.print("[Bataille de boue] ");
	}
	
	@Override
	public boolean canBePlayed(Joueur j) {
		return true; //il y a place illimité dans les bornes.
	}
}

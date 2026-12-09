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
	
	
	public void tactique() {
		if (this.isColinMaillard) {
			///Faire effet de la carte tactique du colin mallard
		}
		else {
			///Faire effet de la carte tactique de la bataille de boue
		}
	}
}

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
}

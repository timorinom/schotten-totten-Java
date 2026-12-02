package schotten;

public class TactiqueEffetBorne extends Carte {
	private boolean isColinMallard;
	
	public TactiqueEffetBorne(boolean isColinMallard) {
		super(true);
		this.isColinMallard= isColinMallard;	
	}
	
	public boolean IsColin() {
		return this.isColinMallard;
	}
	public void tactique() {
		if (this.IsColin()) {
			///Faire effet de la carte tactique du colin mallard
		}
		else {
			///Faire effet de la carte tactique de la bataille de boue
		}
	}
}

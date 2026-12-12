package schotten;

public abstract class TactiqueRuse extends Carte {
	
	public TactiqueRuse() {
		super(true);
	}
	
	public abstract void Tactique(Joueur j);
	
}

package schotten;

public class TactiqueEffetBorne extends Carte {
	
	
	public TactiqueEffetBorne() {
		super(true);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void afficherCarte() {
		System.out.print("Devrait être override (tactique effet borne) ");
	}
	
	@Override
	public boolean canBePlayed(Joueur j) {
		return true; //il y a place illimité dans les bornes.
	}
}

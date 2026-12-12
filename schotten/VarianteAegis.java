package schotten;

public class VarianteAegis extends TactiqueRuse{

	
	//protège une borne de toute nouvelle pose de carte Tactique/variante
	@Override
	public void Tactique(Joueur j) {
		
		
	}
	
	public void afficherCarte() {
		System.out.print("[Aegis] ");
	}
	
	@Override
	public boolean canBePlayed(Joueur j) {
		return true;
	}

}

package schotten;

public class VarianteSukuna extends TactiqueRuse {

	//rajoute une borne en bout de jeu (après la 9)
	@Override
	public void Tactique(Joueur j) {
		Frontiere.addNewBorne();
		System.out.println("Nouvelle Borne créé à l'emplacement n°9 !");
		return;
		
	}
	
	public void afficherCarte() {
		System.out.print("[Sukuna] ");
	}
	
	@Override
	public boolean canBePlayed(Joueur j) {		
		return true;
	}
}

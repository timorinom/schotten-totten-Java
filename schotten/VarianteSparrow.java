package schotten;

public class VarianteSparrow extends TactiqueRuse{

	//inverse 2 côté de bornes
	@Override
	public void Tactique(Joueur j) {
		if(j.getJoueur1or2()) System.out.println("Joueur 1 : ");
		else System.out.println("Joueur 2 : ");
		
		boolean poser = false;

		while(!poser) {
			try {
				
				System.out.println("Choisissez quelle Borne vous voulez inverser (vous ne pouvez pas choisir une borne pleine du côté adverse, entrez sa position).");
				Borne borne = Frontiere.getBorne(Integer.parseInt(Partie.scanner.nextLine()));
				
				
				
				if(!borne.isBorneFull(!j.getJoueur1or2()) && !borne.getBorneWon()) {

					for(Carte carte : borne.getBorneEffects()) {
						if(carte instanceof VarianteAegis) throw new Exception("Borne protégée par Aegis, vous ne pouvez pas y jouer une carte tactique");
					}
					
					borne.inverseListCard();
					poser = true;
				}
				else throw new Exception("La borne selectionnée est déjà pleine ou déjà remporté.");
				
			} catch (Exception e) {
				if(e.getMessage() != null) System.out.println(e.getMessage());
				System.out.println("Valeur incorrecte, recommencez !");
			}			
		}
		
		return;		
		
	}
	
	@Override
	public boolean canBePlayed(Joueur j) {
		for(int i = 0; i<Frontiere.getNbBornes(); i++) {
			if(!Frontiere.getBorne(i).isBorneFull(!j.getJoueur1or2())) return true;   
		}
		return false;
	}

	
	public void afficherCarte() {
		System.out.print("[Sparrow] ");
	}
}

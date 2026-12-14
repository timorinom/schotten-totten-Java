package schotten;

public class TactiqueStratege extends TactiqueRuse {

	@Override
	public void afficherCarte() {
		System.out.print("[Stratège] ");
	}
	
	@Override
	public void Tactique(Joueur j) {
		if(j.getJoueur1or2()) System.out.println("Joueur 1 : ");
		else System.out.println("Joueur 2 : ");
		
		boolean poser = false;

		while(!poser) {
			try {
				
				System.out.println("Choisissez quelle Borne vous voulez modifier (choisir une borne ou il y a déjà une de vos cartes, entrez sa position");
				Borne borne = Frontiere.getBorne(Integer.parseInt(Partie.scanner.nextLine()));
				
				if(!borne.isBornEmpty(j.getJoueur1or2()) && !borne.getBorneWon()) {
					
					for(Carte carte : borne.getBorneEffects()) {
						if(carte instanceof VarianteAegis) throw new Exception("Borne protégée par Aegis, vous ne pouez pas y jouer une carte tactique");
					}
					
					System.out.println("Choisissez quelle Carte Clan de cette borne vous voulez modifier (entrez sa position).");
					Carte carteToMove = borne.getCarteListJoueur(j.getJoueur1or2(), Integer.parseInt(Partie.scanner.nextLine()));
					
					if(carteToMove.getIsTactique()) throw new Exception("Vous ne pouvez pas choisir une carte Tactique, uniquement une Carte Clan");
					
					
					
					System.out.println("Dans quelle borne souhaitez vous maintenant mettre cette carte ? (choisir une borne avec un espace disponible)");
					Borne newBorne = Frontiere.getBorne(Integer.parseInt(Partie.scanner.nextLine()));
					
					for(Carte carte : borne.getBorneEffects()) {
						if(carte instanceof VarianteAegis) throw new Exception("Borne protégée par Aegis, vous ne pouez pas y jouer une carte tactique");
					}
					
					if(newBorne.isBorneFull(j.getJoueur1or2())) throw new Exception("Cette borne est déjà pleine !");
					newBorne.addCarteToListCarte(j.getJoueur1or2(), carteToMove);
					borne.removeCarteFromListJoueur(j.getJoueur1or2(), carteToMove); // on supprime uniquement a la toute fin, de cette manière, si une erreur est levé avant, la carte n'est pas supprimé.
					
					newBorne.isWon(j);
					poser = true;
				}
				else throw new Exception("Aucune de vos cartes se trouvent dans cette borne ou cette borne a déjà été remportée.");
				
			} catch (Exception e) {
				if(e.getMessage() != null) System.out.println(e.getMessage());
				System.out.println("Valeur incorrecte, recommencez !");
			}			
		}
		
		return;
	}

	@Override
	public boolean canBePlayed(Joueur j) {
		if(Frontiere.hasCardAccessibleInBorneSomewhere(j.getJoueur1or2()) && Frontiere.hasPlaceInBorneSomewhere(j.getJoueur1or2())) return true;
		return false;
	}

}

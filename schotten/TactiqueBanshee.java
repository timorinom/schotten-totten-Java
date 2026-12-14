package schotten;

public class TactiqueBanshee extends TactiqueRuse {

	@Override
	public void afficherCarte() {
		System.out.print("[Banshee] ");
	}
	
	@Override
	public void Tactique(Joueur j) {
		if(j.getJoueur1or2()) System.out.println("Joueur 1 : ");
		else System.out.println("Joueur 2 : ");
		
		boolean detruit = false;

		while(!detruit) {
			try {
				
				System.out.println("Choisissez quelle Borne de l'adversaire vous voulez modifier (choisir une borne ou il y a déjà une de ses cartes, entrez sa position");
				Borne borne = Frontiere.getBorne(Integer.parseInt(Partie.scanner.nextLine()));
				
				if((!borne.isBornEmpty(!j.getJoueur1or2()) || borne.getCarteTactiqueEffetBorne(0) != null) && !borne.getBorneWon()) {
					
					for(Carte carte : borne.getBorneEffects()) {
						if(carte instanceof VarianteAegis) throw new Exception("Borne protégée par Aegis, vous ne pouez pas y jouer une carte tactique");
					}
					
					if(!borne.isBornEmpty(!j.getJoueur1or2()) && borne.getCarteTactiqueEffetBorne(0) != null)
					{
						
						
						System.out.println("Si vous souhaitez supprimer une Carte Tactique Effet Borne, tapez '1', sinon tapez '2'");
						int choix = Integer.parseInt(Partie.scanner.nextLine());
						if(choix == 2) {
							System.out.println("Choisissez quelle Carte (Clan ou Tactique) de cette borne vous voulez supprimer (entrez sa position)");
							Carte carteToDestroy = borne.getCarteListJoueur(!j.getJoueur1or2(), Integer.parseInt(Partie.scanner.nextLine()));
							
							borne.removeCarteFromListJoueur(!j.getJoueur1or2(), carteToDestroy);
							
							detruit = true;
						}
						else if(choix == 1) {
							System.out.println("Quelle est la position de la carte Tactique Effet Borne à supprimer ? (Renvoyez un nombre entier)");
							TactiqueEffetBorne carteTactiqueEffetBorne = borne.getCarteTactiqueEffetBorne(Integer.parseInt(Partie.scanner.nextLine()));
							borne.removeCarteFromListTactiqueEffetBorne(carteTactiqueEffetBorne);
							detruit = true;
						}
					}
					else if(!borne.isBornEmpty(!j.getJoueur1or2())) {
						System.out.println("Choisissez quelle Carte (Clan ou Tactique) de cette borne vous voulez supprimer (entrez sa position)");
						Carte carteToDestroy = borne.getCarteListJoueur(!j.getJoueur1or2(), Integer.parseInt(Partie.scanner.nextLine()));
						
						borne.removeCarteFromListJoueur(!j.getJoueur1or2(), carteToDestroy);
						
						detruit = true;
					}
					else {
						System.out.println("Quelle est la position de la carte Tactique à supprimer ? (Renvoyez un nombre entier)");
						TactiqueEffetBorne carteTactiqueEffetBorne = borne.getCarteTactiqueEffetBorne(Integer.parseInt(Partie.scanner.nextLine()));
						borne.removeCarteFromListTactiqueEffetBorne(carteTactiqueEffetBorne);
						detruit = true;
					}
					
					
				}
				else throw new Exception("Aucune de ses cartes se trouvent dans cette borne ou la borne est déjà remportée.");
				
			} catch (Exception e) {
				if(e.getMessage() != null) System.out.println(e.getMessage());
				System.out.println("Valeur incorrecte, recommencez !");
			}			
		}
		
		return;
	}

	@Override
	public boolean canBePlayed(Joueur j) {
		if(!Frontiere.hasCardAccessibleInBorneSomewhere(!j.getJoueur1or2()) && !Frontiere.hasTactiqueEffetBorneAccessibleInBorneSomewhere()) return false; //on veut savoir si il y a des cartes que l'on peut supprimer quelque part chez l'adversaire.
		return true;
	}

}

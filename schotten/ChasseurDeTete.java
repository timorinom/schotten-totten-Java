
package schotten;

import java.security.DrbgParameters.NextBytes;

public class ChasseurDeTete extends TactiqueRuse {
	
	
	@Override
	public void afficherCarte() {
		System.out.print("[Chasseur de tête] ");
	}
	
	@Override
	public void Tactique(Joueur j) {
		
		if(j.getJoueur1or2()) System.out.println("Joueur 1 : ");
		else System.out.println("Joueur 2 : ");

		j.removeCarteFromListCartes(this);
		
		int i = 0;
		while(i<3)
		{
			try {
				if(!Pioche.isPiocheClanEmpty() && !Pioche.isPiocheTactiqueEmpty()) {
					System.out.println("Choisissez dans quelle pioche vous souhaitez piocher (entrez 'clan' ou 'tactique').");
					String choix = Partie.scanner.nextLine(); 
					if(choix.equals("clan")) { 
						j.piocher(true); //true pour la pioche clan
						i+=1;
					}
					
					else if (choix.equals("tactique")) {
						j.piocher(false); //false pour la pioche tactique
						i+=1;
					}
					else throw new Exception("Choix incorrect : 'clan' ou 'tactique'");
				}
				else if(Pioche.isPiocheClanEmpty() && Pioche.isPiocheTactiqueEmpty()) System.out.println("Malheureusement toutes les pioches sont vides, néanmoins vous êtes obligés de défausser 2 cartes.");
				else if(Pioche.isPiocheClanEmpty()) {
					System.out.println("Il n'y a plus de carte dans la pioche Clan, vous piochez donc automatiquement uen carte Tactique.");
					j.piocher(false);
					i+=1;
				}
				else {
					System.out.println("Il n'ya plus de carte tactique dans la pioche tactique, vous piochez donc automatiquement une carte Clan.");
					j.piocher(true);
					i+=1;
				}
				j.afficherMain();
			} catch (Exception e) {
				if(e.getMessage() != null) System.out.println(e.getMessage());
				System.out.println("Valeurs incorrect ! Attendu : 'clan' ou 'tactique' ");
			}
		}
		i = 0;
		while(i<2) {
			try {
				if(j.isHandEmpty()) return; //si le joueur ne possède plus de carte, on considère que'il n'a pas besoin d'en défausser. 
				System.out.println("Indiqué l'entier de l'indice de la carte que vous voulez défausser (de 1 à votre nombre maximum de carte).");
				int choix = Integer.parseInt(Partie.scanner.nextLine());
				j.removeCarteFromListCartes(j.getCarte(choix));
				i+=1;
				j.afficherMain();
			} catch (Exception e) {
				System.out.println("Valeurs incorrect ! Attendu : un nombre entier");
			}
		}
		
		
		return;	
	}

	@Override
	public boolean canBePlayed(Joueur j) {
		return true; //le chasseur de t^te peut toujours être joué, même si il n'y a plus de carte à piocher, ni a défausser (ce n'est pas apréciser dans les règles, c'est une décision arbitraire).
	}
}

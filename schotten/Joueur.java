package schotten;

import java.util.*;

public class Joueur {
	private boolean numJoueur; //true = joueur1, false = joueur2
	private ArrayList<Carte> listCartes;
	private boolean bot = false;
	
	public Joueur(boolean j1or2, boolean bot) {
		this.numJoueur = j1or2;
		this.listCartes = new ArrayList<Carte>();
		this.bot = bot;
		
		int nbHandCard = 6; //sans les cartes tactiques.
		if(Partie.isPlayingWithTactique())  nbHandCard = 7; //7 cartes par joueur avec les cartes Tactiques
		
		for(int i = 0; i<nbHandCard; i++) {
			this.listCartes.add(Pioche.getCarteClan());
		}
	}
	
	public Carte getCarte(int index) {
		return this.listCartes.get(index);
	}
	
	public void afficherMain() {
		System.out.println("Votre main est composé de : ");
		for(int i = 0; i<this.listCartes.size(); i++) {
			System.out.print(i + ".");
			this.listCartes.get(i).afficherCarte();
		}
		System.out.println("");
	}
	
	public void removeCarteFromListCartes(Carte carte) {
		this.listCartes.remove(carte);
	}
	
	//verifier en amont (dans la méthode qui appelle celle-ci) si la pioche n'est pas déjà vide.
	public void piocher(boolean pioche1ou2) { //vrai = pioche Clan, faux = pioche Tactique
		if(pioche1ou2) this.listCartes.add(Pioche.getCarteClan());
		else this.listCartes.add(Pioche.getCarteTactique());
	}
	
	public boolean getJoueur1or2() {
		return this.numJoueur;
	}	

	public boolean isHandEmpty() {
		return listCartes.size() == 0;
	}

	public void jouer(Joueur adversaire) {
		Frontiere.afficherBorne();
		System.out.print("Tour de Joueur ");
		if(this.getJoueur1or2()) System.out.println("1 de jouer :");
		else System.out.println("2 de jouer : ");
		
		int i = 0;
		Carte carteChoisi = null;
		while(i < 1) {
			try {
				this.afficherMain();
				
				System.out.println("Choisissez la carte de votre main que vous souhaitez jouer (indice entier de 1 à votre nombre max de carte en main).");
				int choix = Integer.parseInt(Partie.scanner.nextLine());
				carteChoisi = listCartes.get(choix);
				
				System.out.print("Vous avez choisi : ");
				carteChoisi.afficherCarte();
				System.out.println("");
				
				//Si la carte choisi est une carte Clan ou une carte d'Elite, on peut la poser normalement dans une borne.
				if(!carteChoisi.getIsTactique() || carteChoisi instanceof TroupesElites) { 
					
					System.out.println("Dans quelle borne souhaitez vous posez cette carte ? (choisissez une borne non pleine).");
					
					choix = Integer.parseInt(Partie.scanner.nextLine());
					Borne borne = Frontiere.getBorne(choix); //on récupère la borne ou on veut poser la carte
					
					if(borne.isBorneFull(this.getJoueur1or2())) throw new Exception("Borne déjà pleine"); // on vérifie que la borne en question n'est pas déjà pleine du côté du joueur qui veut poser sa carte
					
					borne.addCarteToListCarte(this.getJoueur1or2(), carteChoisi); // on pose la carte
					borne.isWon(this); //est ce que la borne a été rempli, si oui est ce que quelqu'un à gagner ?
					this.removeCarteFromListCartes(carteChoisi);
					i+=1;
				}
				else if(carteChoisi instanceof TactiqueEffetBorne) {
					System.out.println("Dans quelle borne souhaitez vous posez cette carte ? (choisissez une borne non pleine).");
					
					choix = Integer.parseInt(Partie.scanner.nextLine());
					Borne borne = Frontiere.getBorne(choix); //on récupère la borne ou on veut poser la carte
					
					if(borne.getBorneWon()) throw new Exception("Borne déjà pleine"); //si la borne est déjà gagné, on ne peut plus la modifier.
					
					borne.addCarteToListTactiqueEffetBorne((TactiqueEffetBorne) carteChoisi);
					this.removeCarteFromListCartes(carteChoisi);
					i+=1;
				}
				else {//il ne nous reste plus que les cartes tactiques ruses comme choix possible.
					((TactiqueRuse) carteChoisi).Tactique(this);
					this.removeCarteFromListCartes(carteChoisi);
					i+=1;
				}
					
			} catch (Exception e) {
				System.out.println(e.getMessage());
				System.out.println("Valeur incorrect ! (dans script Joueur)");
				// TODO: handle exception
			}			
		}		

		i=0;
		while(i<1 && !(carteChoisi instanceof ChasseurDeTete)) {
			try {
				if(!Pioche.isPiocheClanEmpty() && !Pioche.isPiocheTactiqueEmpty()) {
					System.out.println("Choisissez dans quelle pioche vous souhaitez piocher (entrez 'clan' ou 'tactique').");
					String choix = Partie.scanner.nextLine(); 
					if(choix.equals("clan")) { 
						piocher(true); //true pour la pioche clan
						i+=1;
					}
					
					else if (choix.equals("tactique")) {
						piocher(false); //false pour la pioche tactique
						i+=1;
					}
				}
				else if(Pioche.isPiocheClanEmpty() && Pioche.isPiocheTactiqueEmpty()) System.out.println("Malheureusement toutes les pioches sont vides, néanmoins vous êtes obligés de défausser 2 cartes.");
				else if(Pioche.isPiocheClanEmpty()) {
					System.out.println("Il n'y a plus de carte dans la pioche Clan, vous piochez donc automatiquement uen carte Tactique.");
					piocher(false);
					i+=1;
				}
				else {
					System.out.println("Il n'ya plus de carte tactique dans la pioche tactique, vous piochez donc automatiquement une carte Clan.");
					piocher(true);
					i+=1;
				}
			} catch (Exception e) {
				System.out.println("Valeurs incorrect ! Attendu : 'clan' ou 'tactique' ");
			}
		}
		
		System.out.println("Maintenant que vous avez joué et pioché, c'est au tour de l'adversaire : ");
		adversaire.jouer(this);
		return;
		
	
	}
	
	
}

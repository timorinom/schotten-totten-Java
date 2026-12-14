package schotten;

import java.util.*;
import java.io.*;

public class Joueur implements Serializable{
	private static final long serialVersionUID=1L;
	
	private boolean numJoueur; //true = joueur1, false = joueur2
	private boolean hasPlayedJoker;
	private int nbTactiquePlayed;
	private ArrayList<Carte> listCartes;
	//private boolean bot=false;//A ENLEVER POST-PHASE DE TEST
	private static final int MAX_BOT_ATTEMPTS = 50;
	
	public Joueur(boolean j1or2) {
		this.numJoueur = j1or2;
		this.listCartes = new ArrayList<Carte>();
		this.hasPlayedJoker = false;
		this.nbTactiquePlayed = 0;
		
		int nbHandCard = 6; //sans les cartes tactiques.
		if(Partie.isPlayingWithTactique())  nbHandCard = 7; //7 cartes par joueur avec les cartes Tactiques
		
		for(int i = 0; i<nbHandCard; i++) {
			this.listCartes.add(Pioche.getCarteClan());
		}
	}
	
	public Carte getCarte(int index) {
		return this.listCartes.get(index);
	}
	
	public ArrayList<Carte> getMain(){ ///Utilise dans les Strategies pour choisirCarte
		return new ArrayList<Carte>(this.listCartes);
	}
	
	public int getHandSize() {
		return this.listCartes.size();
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
	//version plus complique de piocher() avec des verifications de si vide et tout
	private boolean piocherFinDeTour() {
		boolean clanVide = Pioche.isPiocheClanEmpty();
		boolean tactiqueVide = Pioche.isPiocheTactiqueEmpty();

		if(clanVide && tactiqueVide) {
			System.out.println("Toutes les pioches sont vides, vous ne piochez pas.");
			return false;
		}
		else if(!Partie.isPlayingWithTactique()) { //sans les cartes Tactiques, on ne pioche que des cartes Clan
			if(!clanVide) this.piocher(true);
		}
		else if(clanVide) {
			System.out.println("Il n'y a plus de carte dans la pioche Clan, vous piochez donc automatiquement une carte Tactique.");
			this.piocher(false);
		}
		else if(tactiqueVide) {
			System.out.println("Il n'y a plus de carte dans la pioche Tactique, vous piochez donc automatiquement une carte Clan.");
			this.piocher(true);
		}
		else {
			this.piocher(this.choisirPioche());
		}
		return true;
	}
	
	public boolean getJoueur1or2() {
		return this.numJoueur;
	}	

	public boolean isHandEmpty() {
		return listCartes.size() == 0;
	}
	
	public boolean estBot() {
		return false;
	}
	
	protected Carte choisirCarte() {
		this.afficherMain();
		System.out.println("Choisissez la carte de votre main que vous souhaitez jouer (indice entier de 1 à votre nombre max de carte en main).");
		return this.getCarte(Integer.parseInt(Partie.scanner.nextLine()));
	}
	
	protected Borne choisirBorne(Carte carte) {
		System.out.println("Dans quelle borne souhaitez vous posez cette carte ? (choisissez une borne non pleine).");
		return Frontiere.getBorne(Integer.parseInt(Partie.scanner.nextLine()));
	}
	
	protected boolean choisirPioche() {
		while(true) {
			this.afficherJoueur1or2();
			System.out.println("choisissez dans quelle pioche vous souhaitez piocher (entrez 'clan' ou 'tactique').");
			String choix = Partie.scanner.nextLine().trim(); 
			if(choix.equals("clan")) return true;
			if(choix.equals("tactique")) return false;
			System.out.println("Valeur incorrect ! Attendu : 'clan' ou 'tactique' ");
		}
	}
	///Apres 50 Tentatives du bot, le botIA mettrait juste la premiere carte car on ne veut pas qu'il soit bloque dans un infinite loop
	private boolean poserCoupDeSecours() {
		for(Carte carte : this.getMain()) {
			if(carte instanceof TactiqueEffetBorne) continue; //que des cartes Clan, pour ne pas avoir a choisir la valeur d'une carte Elite, ce qui pourrait etre un choix trop long
			for(int i = 0; i < Frontiere.getNbBornes(); i++) {
				Borne borne = Frontiere.getBorne(i);
				if(borne.getBorneWon() || borne.isBorneFull(this.numJoueur)) continue;

				borne.addCarteToListCarte(this.numJoueur, carte);
				this.removeCarteFromListCartes(carte);
				borne.isWon(this);
				return true;
			}
		}
		return false; //aucun coup possible
	}
	
	public boolean jouerTour() {
		System.out.print("Tour de ");
		this.afficherJoueur1or2();
		System.out.println(" de jouer : ");
		
		if(this.isHandEmpty()) {
			System.out.println("Main vide, le tour est passé.");
			return false;
		}
		

		Carte carteChoisie = null;
		boolean aJoue = false;
		boolean passe = false;
		boolean hasPioche = false;
		int essais = 0;
		
		if(!this.peutPoserCarte()) {
			System.out.println("Vous ne pouvez jouez aucune de vos carte actuellement");
			passe = true;
		}

		while(!aJoue && !passe) {
			try {
				essais++;
				if(this.estBot() && essais > MAX_BOT_ATTEMPTS) {
					System.out.println("Le bot n'arrive pas à choisir : il joue un coup de secours.");
					aJoue = this.poserCoupDeSecours();
					passe = !aJoue; //s'il n'y a vraiment aucun coup possible, le bot passe son tour
					carteChoisie = null; //pour que la pioche de fin de tour ait bien lieu
					continue;
				}

				carteChoisie = this.choisirCarte();

				if(carteChoisie == null) {
					System.out.println("Aucune carte jouable, le tour est passé.");
					passe = true;
					continue;
				}
				//il faudrait égalemetn que le joueur puisse jouer une carte (imaginons que toutes ses bornes soient pleines de sont côté, il ne peut donc plus jouer de carteClan.
				else if(carteChoisie instanceof TactiqueRuse && !((TactiqueRuse) carteChoisie).canBePlayed(this)) throw new Exception("Cette carte tactique ne peut pas être joué actuellement");
				
				else if(carteChoisie instanceof TactiqueJoker && hasPlayedJoker) throw new Exception("Vous avez déjà joué une carte Joker, vous ne pouvez pas en jouer plus d'une par partie.");

				if(carteChoisie.getIsTactique() && this.nbTactiquePlayed > Partie.getNbTactiquePlayed(!this.numJoueur)) throw new Exception("Vous ne pouvez pas jouer plus de 1 carte Tactique de plus que votre adversaire. Nombre joué actuellement : " + this.nbTactiquePlayed);
				
				System.out.print("Carte choisie : ");
				carteChoisie.afficherCarte();
				System.out.println("");
				

				//Si la carte choisi est une carte Clan ou une carte d'Elite, on peut la poser normalement dans une borne.
				if(carteChoisie instanceof CarteClan || carteChoisie instanceof TroupesElites) {
					Borne borne = this.choisirBorne(carteChoisie);

					if(borne == null) throw new Exception("Aucune borne choisie");
					else if(borne.getBorneWon()) throw new Exception("Borne déjà remportée");
					else if(borne.isBorneFull(this.numJoueur)) throw new Exception("Borne déjà pleine");
					else if(carteChoisie.getIsTactique()) {
						for(Carte carte : borne.getBorneEffects()) {
							if(carte instanceof VarianteAegis) throw new Exception("Borne protégée par Aegis, vous ne pouez pas y jouer une carte tactique");
						}
					}

					borne.addCarteToListCarte(this.numJoueur, carteChoisie); // on pose la carte
					this.removeCarteFromListCartes(carteChoisie);
					borne.isWon(this); //est ce que la borne a été rempli, si oui est ce que quelqu'un à gagner ?
					if(carteChoisie instanceof TactiqueJoker) hasPlayedJoker = true;
					if(carteChoisie.getIsTactique()) this.nbTactiquePlayed +=1;
					aJoue = true;
				}
				else if(carteChoisie instanceof TactiqueEffetBorne) {
					Borne borne = this.choisirBorne(carteChoisie);
					
					if(borne == null) throw new Exception("Aucune borne choisie");
					else if(borne.getBorneWon()) throw new Exception("Borne déjà remportée");
					else if(carteChoisie.getIsTactique()) {
						for(Carte carte : borne.getBorneEffects()) {
							if(carte instanceof VarianteAegis) throw new Exception("Borne protégée par Aegis, vous ne pouvez pas y jouer une carte tactique");
						}
					}

					borne.addCarteToListTactiqueEffetBorne((TactiqueEffetBorne) carteChoisie);
					this.removeCarteFromListCartes(carteChoisie);
					this.nbTactiquePlayed +=1;
					aJoue = true;
				}
				else {//il ne nous reste plus que les cartes tactiques ruses comme choix possible.
					((TactiqueRuse) carteChoisie).Tactique(this);
					if(!(carteChoisie instanceof ChasseurDeTete)) this.removeCarteFromListCartes(carteChoisie);
					this.nbTactiquePlayed +=1;
					aJoue = true;
				}

			} catch (Exception e) {
				if(e.getClass() == Exception.class) System.out.println(e.getMessage());
				System.out.println("Valeur incorrecte, recommencez !");
			}
		}

		//la partie peut se terminer en posant la carte, ou le chasseur de tête a déjà fait piocher le joueur.
		if(!Frontiere.isPartieFinie() && !(carteChoisie instanceof ChasseurDeTete)) {
			hasPioche = this.piocherFinDeTour();
		}
		Frontiere.afficherBorne();
		
		if(passe && !hasPioche) {
			return false;
		}
		else {
			return true;
		}
		//return aJoue; si le joueur a piocher, il pourra peut être jouer a la prochaine manche, ou si le joueur a juste jouer mais pas piocher, il pourra peut être jouer a la prochaine manche
		//par contre si il ne pioche pas et ne joue pas, il sera toujours bloquer.
	}

	public void afficherJoueur1or2() {
		if(this.numJoueur) System.out.print("\u001B[1mJoueur 1 \u001B[0m");
		else System.out.print("\u001B[1mJoueur 2 \u001B[0m");
	}

	private boolean peutPoserCarte() {
		for(Carte carte : listCartes) {
			//si la carte est tactique, mais que l'on a joué plus de carte tactique que l'adversaire, ou si la carte est un Joker ET que l'on en a déjà joué un, alors on ne peut pas jouer cette carte. 
			if((carte.getIsTactique() && this.nbTactiquePlayed > Partie.getNbTactiquePlayed(!this.numJoueur)) || (carte instanceof TactiqueJoker && this.hasPlayedJoker)) {
				continue;
			}
			if(carte.canBePlayed(this)) {
				return true;
			}
		}
		return false;
	}


	public int getNbTactiquePlayed() {
		return this.nbTactiquePlayed;
	}

}

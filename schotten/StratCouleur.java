package schotten;

import java.util.*;

public class StratCouleur implements Strategie {
	private final String nom = "Couleur";
	private Borne meilleurBorne = null;
	
	public String getNom() {
		return this.nom;
	}

	@Override
	public Carte choisirCarte(Joueur j) {
		Carte bestCard=null;
		meilleurBorne = null;
		
		int bestScore = -1;
		ArrayList<Carte> main = j.getMain();

		for	(Carte carte : main) {
			if (!(carte instanceof CarteClan)) {
				continue;
			}
			for (Borne borne : Frontiere.getListeBornes()) {
				if (borne.isBorneFull(j.getJoueur1or2())) {
					continue;
				}
				int score = scorePose(j, (CarteClan) carte, borne);
				if (score > bestScore) {
					bestScore = score;
					bestCard = carte;
					meilleurBorne = borne;
				}
			}
		}
		if (bestScore == -1) {
			for (Borne borne : Frontiere.getListeBornes()) {
				if(borne.isBornEmpty(j.getJoueur1or2())) {
					meilleurBorne = borne;
					break;
				}
			}
			if(meilleurBorne == null) {
				for (Borne borne : Frontiere.getListeBornes()) {
					if(!borne.isBorneFull(j.getJoueur1or2())) { 
						meilleurBorne = borne;
						break;
					}
				}
			}
		}
		/*System.out.println("::::::::::::::::::::::::::::::::");
		j.afficherMain();
		bestCard.afficherCarte();
		meilleurBorne.afficherBorne();
		System.out.println("::::::::::::::::::::::::::::::::");*/
		return bestCard;
	}

	public int scorePose(Joueur j, CarteClan carte, Borne borne) {
		int cardVal = carte.getNumber().ordinal();
		ArrayList<Carte> botBorneCards = borne.getBorneCards(j.getJoueur1or2());
		ArrayList<Carte> oppBorneCards = borne.getBorneCards(!j.getJoueur1or2());
		int botBorneCardsSize = botBorneCards.size();

		int BonusCouleur=100;
		
		
		if (borne.getBorneEffects().isEmpty()) {
			//carte.afficherCarte();
			int addedBotAverageVal = (3-botBorneCardsSize)*5;
			if (this.couleurPossible(botBorneCards,carte.getCouleur()) && !borne.isBornEmpty(j.getJoueur1or2())) {
				//System.out.println("Couleur possible, aucun tactiqueEffet score = " +(borne.somme(botBorneCards)+cardVal+ BonusCouleur+addedBotAverageVal));
				return (borne.somme(botBorneCards)+cardVal/*+addedBotAverageVal*/)/**(botBorneCardsSize+1)*/ + BonusCouleur+addedBotAverageVal;
			}
			else if(borne.isBornEmpty(j.getJoueur1or2())){
				//System.out.println("Couleur impossible, score = "+ (cardVal + addedBotAverageVal));
				return cardVal + addedBotAverageVal;
			}
			else {
				
				//System.out.println("Somme : score = " + (borne.somme(botBorneCards)+cardVal));
				return borne.somme(botBorneCards)/*+addedBotAverageVal*/+cardVal;
			}
		}
		else {
			for (TactiqueEffetBorne tact : borne.getBorneEffects()) {
				if (tact instanceof TactiqueBatailleDeBoue) {
					if (this.couleurPossible(botBorneCards,carte.getCouleur()) && !borne.isBornEmpty(j.getJoueur1or2())) {
						return (borne.somme(botBorneCards)+cardVal+ BonusCouleur);
					}
					else if(borne.isBornEmpty(j.getJoueur1or2())){
						return cardVal + 27;
					}
					else {	
						return borne.somme(botBorneCards)+cardVal;
					}
				}
				if(tact instanceof TactiqueColinMaillard) {
					int addedBotAverageVal = (3-botBorneCardsSize)*5;
					int score = sommeClan(botBorneCards);
					score+= addedBotAverageVal + cardVal;
					int opponentHandSize = borne.getBorneCards(!j.getJoueur1or2()).size();
					int addedAverageVal = (3-opponentHandSize)*6;
					if (score<addedAverageVal+sommeClan(oppBorneCards)) {
						///Score inferieur, un des pires scenarios car ca garantit la borne a l'adversaire, donc score minimal, 1;
						return 1;
					}
					else {
						//System.out.println(score + " + " + 100);
						return 100 + score;
					}					
				}
				int addedBotAverageVal = (3-botBorneCardsSize)*5;
				if (this.couleurPossible(botBorneCards,carte.getCouleur())) {
					return (borne.somme(botBorneCards)+cardVal+addedBotAverageVal)*(botBorneCardsSize+1);
				}
				else {
					return borne.somme(botBorneCards)+addedBotAverageVal+cardVal;
				}
			}
		}
		return 0;
	}
	
	private int sommeClan(ArrayList<Carte> cartes) {
		int somme = 0;
		for (Carte c : cartes) {
			if (c instanceof CarteClan) {
				somme += ((CarteClan) c).getNumber().ordinal();
			}
		}
		return somme;
	}
	
	public boolean couleurPossible(ArrayList<Carte> cardsInOurBorne, Couleur couleur) {
		for (Carte card : cardsInOurBorne) {
			if (((CarteClan)card).getCouleur() != couleur) {
				return false;
			}
		}
		return true;
	}
	
	@Override
	public Borne choisirBorne(Joueur j, Carte carte) {
		return meilleurBorne;
	}

	@Override
	public boolean choisirPiocheClan(Joueur j) {
		// Pour l'instant, cette strategie ne sait pas utiliser les cartes tactiques
		return true;
	}
	
	

}

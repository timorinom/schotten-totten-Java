package schotten;

import java.util.*;

public class StratCouleur implements Strategie {
	private final String nom = "Couleur";
	
	public String getNom() {
		return this.nom;
	}

	@Override
	public Carte choisirCarte(Joueur j) {
		Carte bestCard=null;
		double bestScore = -1;
		ArrayList<Carte> main = j.getMain();

		for	(Carte carte : main) {
			if (!(carte instanceof CarteClan)) {
				continue;
			}
			for (int i=0; i<Frontiere.getNbBornes(); i++) {
				Borne currBorne= Frontiere.getBorne(i);
				if (currBorne.isBorneFull(j.getJoueur1or2())) {
					continue;
				}
				double score = scorePose(j, (CarteClan) carte, currBorne);
				if (score> bestScore) {
					bestScore = score;
					bestCard = carte;
				}
			}
		}
		return bestCard;
	}

	public double scorePose(Joueur j, CarteClan carte, Borne borne) {
		double cardVal = (double)carte.getNumber().ordinal();
		ArrayList<Carte> botBorneCards = borne.getBorneCards(j.getJoueur1or2());
		ArrayList<Carte> oppBorneCards = borne.getBorneCards(!j.getJoueur1or2());
		double botHandSize = (double)botBorneCards.size();

		if (oppBorneCards.size()==0) {
			return cardVal;
		}
		if (borne.getBorneEffects().isEmpty()) {
			double addedBotAverageVal = (3-botHandSize)*5;
			if (this.couleurPossible(botBorneCards,carte.getCouleur())) {
				return (double)(borne.somme(botBorneCards)+cardVal+addedBotAverageVal)*(botBorneCards.size()+1);
			}
			else {
				return (double)borne.somme(botBorneCards)+addedBotAverageVal+cardVal;
			}
		}
		else {
			for (TactiqueEffetBorne tact : borne.getBorneEffects()) {
				if (tact instanceof TactiqueBatailleDeBoue) {
					double malus = -5;
					double addedBotAverageVal = (4-botHandSize)*5;
					if (this.couleurPossible(botBorneCards,carte.getCouleur())) {
						return (double)(borne.somme(botBorneCards)+cardVal+addedBotAverageVal)*(botBorneCards.size()+1)+malus;
					}
					else {
						return (double)borne.somme(botBorneCards)+addedBotAverageVal+cardVal;
					}
				}
				else if(tact instanceof TactiqueColinMaillard) {
					double addedBotAverageVal = (3-botHandSize)*5;
					double score = sommeClan(botBorneCards);
					score+= addedBotAverageVal+ cardVal;
					if (3>borne.getBorneCards(!j.getJoueur1or2()).size()) {
						double opponentHandSize = borne.getBorneCards(!j.getJoueur1or2()).size();
						double addedAverageVal = (3-opponentHandSize)*5;
						if (score<addedAverageVal+sommeClan(oppBorneCards)) {
							///Score inferieur, un des pires scenarios car ca garantit la borne a l'adversaire, donc score minimal, 1;
							return 1;
						}

					}
					return score;
				}
				double addedBotAverageVal = (3-botHandSize)*5;
				if (this.couleurPossible(botBorneCards,carte.getCouleur())) {
					return (double)(borne.somme(botBorneCards)+cardVal+addedBotAverageVal)*(botBorneCards.size()+1);
				}
				else {
					return (double)borne.somme(botBorneCards)+addedBotAverageVal+cardVal;
				}
			}
		}
		return 0;
	}
	
	private double sommeClan(ArrayList<Carte> cartes) {
		double somme = 0;
		for (Carte c : cartes) {
			if (c instanceof CarteClan) {
				somme += ((CarteClan) c).getNumber().ordinal();
			}
		}
		return somme;
	}
	
	public boolean couleurPossible(ArrayList<Carte> cards, Couleur couleur) {
		for (Carte card : cards) {
			if (((CarteClan)card).getCouleur() != couleur) {
				return false;
			}
		}
		return true;
	}
	
	@Override
	public Borne choisirBorne(Joueur j, Carte carte) {
		Borne bestBorne=null;
		double bestScore=-1;
		for (int i=0; i<Frontiere.getNbBornes(); i++) {
			Borne currBorne= Frontiere.getBorne(i);
			if (currBorne.isBorneFull(j.getJoueur1or2())) {
				continue;
			}
			else {
				double score = scorePose(j, (CarteClan) carte, currBorne);
				if (score> bestScore) {
					bestScore = score;
					bestBorne = currBorne;
				}
			}
		}
		return bestBorne;
	}

	@Override
	public boolean choisirPiocheClan(Joueur j) {
		// Pour l'instant, cette strategie ne sait pas utiliser les cartes tactiques
		return true;
	}
	
	

}

package schotten;

import java.util.*;

public class StratBrelan implements Strategie {
	private final String nom = "Brelan";
	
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
			if (this.brelanPossible(botBorneCards,cardVal)) {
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
					if (this.brelanPossible(botBorneCards,cardVal)) {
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
							return 1;
						}

					}
					return score;
				}
				double addedBotAverageVal = (3-botHandSize)*5;
				if (this.brelanPossible(botBorneCards,cardVal)) {
					return (double)(borne.somme(botBorneCards)+cardVal+addedBotAverageVal)*(botBorneCards.size()+1);
				}
				else {
					return (double)borne.somme(botBorneCards)+addedBotAverageVal+cardVal;
				}
			}
		}
		return 0;
	}
	
	public boolean brelanPossible(ArrayList<Carte> cards, double cardVal) {
		for (Carte card : cards) {
			if (((CarteClan)card).getNumber().ordinal() != cardVal) {
				return false;
			}
		}
		return true;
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
		///Un bot avec cette strategie ne sait pas jouer des cartes Tactiques
		return false;
	}

}

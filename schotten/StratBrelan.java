package schotten;

import java.util.*;

public class StratBrelan implements Strategie {
	private final String nom = "Brelan";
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
			//System.out.println("Carte suivantes : ");
			if (!(carte instanceof CarteClan)) {
				//System.out.println("Bot a une carte tactique");
				continue;
			}
			for (Borne borne : Frontiere.getListeBornes()) {
				//System.out.println("BORNE suivantes : " + Frontiere.getNumBorne(borne));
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
		int bonusBrelan = 100;
		int maybeFuturBrelan = 20;

		int addedBotAverageVal = (2-botBorneCardsSize)*5;
		//carte.afficherCarte();
		for (TactiqueEffetBorne tact : borne.getBorneEffects()) {
			//System.out.println("Tour dans tactique effet borne");
			if(tact instanceof TactiqueColinMaillard) {
				addedBotAverageVal = (2-botBorneCardsSize)*5;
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
			if (tact instanceof TactiqueBatailleDeBoue) {
				addedBotAverageVal = (3-botBorneCardsSize)*5;
				
				if (this.brelanPossible(botBorneCards,cardVal) && !borne.isBornEmpty(j.getJoueur1or2())) {
					//System.out.println("Bataille de Boue : Brelan possible, aucun tactiqueEffet score = " +(borne.somme(botBorneCards)+cardVal+ bonusBrelan +addedBotAverageVal));
					return (borne.somme(botBorneCards)+cardVal+addedBotAverageVal + bonusBrelan);
				}
				else if(borne.isBornEmpty(j.getJoueur1or2())){
					//est ce que l'on à 2 voir plus de carte possible ensuite ?
					for(Carte otherCard : j.getMain()) {
						if(((CarteClan) otherCard) == carte) continue;
						if(((CarteClan) otherCard).getNumber().ordinal() == carte.getNumber().ordinal()) maybeFuturBrelan +=20;
					}
					//System.out.println("Bataille de boue : Brelan impossible, score = "+ (cardVal + maybeFuturBrelan));
					return cardVal + maybeFuturBrelan;
				}
				else {
					//System.out.println("Bataille de boue : Somme : score = " + (borne.somme(botBorneCards)+cardVal));
					return borne.somme(botBorneCards)+cardVal;
				}
			}
		}
			
			
		if (this.brelanPossible(botBorneCards,cardVal) && !borne.isBornEmpty(j.getJoueur1or2())) {
			//System.out.println("Brelan possible, aucun tactiqueEffet score = " +(borne.somme(botBorneCards)+cardVal+ bonusBrelan +addedBotAverageVal));
			return (borne.somme(botBorneCards)+cardVal+addedBotAverageVal + bonusBrelan);
		}
		else if(borne.isBornEmpty(j.getJoueur1or2())){
			//est ce que l'on à 2 voir plus de carte possible ensuite ?
			for(Carte otherCard : j.getMain()) {				
				CarteClan other = (CarteClan) otherCard;
				if(other == carte) continue;
				if(other.getNumber() == carte.getNumber()) maybeFuturBrelan +=20;
			}
			//System.out.println("Brelan impossible, score = "+ (cardVal + maybeFuturBrelan));
			return cardVal + maybeFuturBrelan;
		}
		else {
			//System.out.println("Somme : score = " + (borne.somme(botBorneCards)+cardVal));
			return borne.somme(botBorneCards)+cardVal;
		}
	}
	
	public boolean brelanPossible(ArrayList<Carte> cards, int cardVal) {
		for (Carte card : cards) {
			if (((CarteClan)card).getNumber().ordinal() != cardVal) {
				return false;
			}
		}
		return true;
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
	
	@Override
	public Borne choisirBorne(Joueur j, Carte carte) {
		return meilleurBorne;
	}

	@Override
	public boolean choisirPiocheClan(Joueur j) {
		///Un bot avec cette strategie ne sait pas jouer des cartes Tactiques
		return true;
	}

}

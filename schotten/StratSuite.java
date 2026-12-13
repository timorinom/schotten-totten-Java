package schotten;

import java.util.*;

///Strategie qui privilegie uniquement les suites (sans prendre en compte les couleurs)
public class StratSuite implements Strategie {
	private final String nom = "Suite";
	
	public String getNom() {
		return this.nom;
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
			if (this.suitePossible(botBorneCards,cardVal)) {
				return (double)(borne.somme(botBorneCards)+cardVal+addedBotAverageVal)*(botBorneCards.size()+1);
			}
			else {
				return (double)borne.somme(botBorneCards)+addedBotAverageVal+cardVal;
			}
		}
		else {
			for (TactiqueEffetBorne tact : borne.getBorneEffects()) {
				if (tact instanceof TactiqueBatailleDeBoue) {
					double malus = -5;///malus car avoir une suite sur une BattailleDeBoue serait tres complique
					///donc privilegie d'autres bornes avec ce malus
					double addedBotAverageVal = (4-botHandSize)*5;
					if (this.suitePossible(botBorneCards,cardVal)) {
						return (double)(borne.somme(botBorneCards)+cardVal+addedBotAverageVal)*(botBorneCards.size()+1)+malus;
					}
					else {
						return (double)borne.somme(botBorneCards)+addedBotAverageVal+cardVal;
					}
				}
				else if(tact instanceof TactiqueColinMaillard) {
					double addedBotAverageVal = (3-botHandSize)*5;
					///5 car c'est la valeur moyenne d'une carte
					//double score =(double)borne.somme(borne.getBorneCards(j.getJoueur1or2()));
					double score = sommeClan(botBorneCards);
					score+= addedBotAverageVal+ cardVal;
					if (3>borne.getBorneCards(!j.getJoueur1or2()).size()) {
						double opponentHandSize = borne.getBorneCards(!j.getJoueur1or2()).size();
						double addedAverageVal = (3-opponentHandSize)*5;
						if (score<addedAverageVal+borne.somme(borne.getBorneCards(!j.getJoueur1or2()))) {
							/// dans ce cas, scorePose = 1 car c'est un tres mauvais choix de garantir la borne a l'adversaire
							return 1;
						}
						
					}
					return score;
				}
				double addedBotAverageVal = (3-botHandSize)*5;
				if (this.suitePossible(botBorneCards,cardVal)) {
					return (double)(borne.somme(botBorneCards)+cardVal+addedBotAverageVal)*(botBorneCards.size()+1);
				}
				else {
					return (double)borne.somme(botBorneCards)+addedBotAverageVal+cardVal;
				}
			}
		}
		return 0;
	}
	
	public boolean suitePossible(ArrayList<Carte> cards, double cardVal) {
		if (cards.size()==0) return true;
		if (cards.size() == 1) {
			CarteClan card = (CarteClan)cards.get(0);
			double distance = Math.abs(card.getNumber().ordinal()-cardVal);
			if (distance>2 || distance==0 ) {
				return false;
			}
			else return true;
		}
		else if (cards.size()==2) {
			double cardVal1 = ((CarteClan)cards.get(0)).getNumber().ordinal();
			double cardVal2 = ((CarteClan)cards.get(1)).getNumber().ordinal();
			if (cardVal1 == cardVal2 || Math.abs(cardVal1-cardVal2)>2){
				return false;
			}
			double distance1= Math.abs(cardVal1-cardVal);
			double distance2 = Math.abs(cardVal2-cardVal);
			return (distance1>=1 && distance1<=2 && distance2>=1 && distance2<=2);
			
		}
		else {
			ArrayList<Double> ord = new ArrayList<Double>();
			for (Carte card : cards) {
				ord.add((double)((CarteClan)card).getNumber().ordinal());
			}
			ord.add(cardVal);
			if (new HashSet<>(ord).size()!=ord.size()) { 
				///l'idee c'est que un hashset n'accepte pas de doublons, donc la taille changerait s'il y a un doublon
				/// cad si la taille change, il y a deux cartes de meme val, donc pas de suite possible (false)
				return false;
			}
			double etendue = Collections.max(ord)-Collections.min(ord);
			return etendue <=ord.size()-1;
		}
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

/*	public Carte highCard(ArrayList<Carte> main) {
		Carte high;
		for	(Carte carte : main) {
			if (!carte.getIsTactique()) {
				
				if (high ==null) {
					high = carte;
				}
				else {
					carte = (CarteClan)carte;
					carte.getNumber().ordinal()
				}
			}
		}
	}*/
	
	///Fonction necessaire dans le cas de la somme des cartes de l'adversaire (Possibilite de cartes autres que clan)
	///Donc la comparaison n'est que necessaire dans le cas d'un EffetBorne ColinMaillard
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
		return true; ///un bot avec ce strategie ne sait que jouer les cartes Clan 
	}
	
}

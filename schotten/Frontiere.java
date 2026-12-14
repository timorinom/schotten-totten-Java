package schotten;

import java.util.*;

public class Frontiere {
	private static ArrayList<Borne> listBorne;
	private static String[] scoreCount; /*null=borneLibre, "Joueur 1"=Joueur1WinBorne, "Joueur 2"=Joueur2WinBorne*/
	private static boolean isPartieFinie=false;
	
	public static void createBorne() {
		listBorne = new ArrayList<Borne>();
		isPartieFinie = false;
		for(int i=0; i<9; i++) {
			listBorne.add(new Borne());
		}
		scoreCount = new String[15];
		Arrays.fill(scoreCount, null); //on remplit les cases du tableau de null, aucun des 2 joueurs n'a gagné de case encore.
		return;
	}
	
	public static boolean isPartieFinie() {
		return isPartieFinie;
	}
	
	public static void afficherBorne() {
		System.out.println("Affichage de l'ensemble du plateau de jeu :");
		
		for(int i=0; i< listBorne.size(); i++) {
			
			System.out.print("\u001B[1mBorne " + i + " : \u001B[0m");
			
			if(listBorne.get(i).getBorneWon()) System.out.println("Borne remporté par : \u001B[1;4m" + scoreCount[i] + "\u001B[0m");	//met en gras et souligne		
			else System.out.println("");
			
			listBorne.get(i).afficherBorne();
		}
	}
	
	public static void checkEnd() {
		
		int scoreJoueur1 = 0;
		int scoreJoueur2 = 0;
		int nombreDeBornePossedeALaSuiteJ1 = 0;
		int nombreDeBornePossedeALaSuiteJ2 = 0;
		
		for(int i=0; i< scoreCount.length; i++) {
			if(nombreDeBornePossedeALaSuiteJ1 >= 3 || nombreDeBornePossedeALaSuiteJ2 >= 3) {
				break;
			}
			
			if(("Joueur 1").equals(scoreCount[i])) {
				nombreDeBornePossedeALaSuiteJ2 = 0;
				nombreDeBornePossedeALaSuiteJ1 ++;
				scoreJoueur1 +=1;
			}
			else if(("Joueur 2").equals(scoreCount[i])) {
				nombreDeBornePossedeALaSuiteJ1 = 0;
				nombreDeBornePossedeALaSuiteJ2 +=1;
				scoreJoueur2+=1;
			}
			else {
				nombreDeBornePossedeALaSuiteJ1 = 0;
				nombreDeBornePossedeALaSuiteJ2 = 0;
			}
		}
		
		
		
		if(scoreJoueur1 >= 5 || scoreJoueur2 >= 5 || nombreDeBornePossedeALaSuiteJ1 >= 3 || nombreDeBornePossedeALaSuiteJ2 >= 3) {
			System.out.println("Partie terminée.");
			if(scoreJoueur1 > scoreJoueur2 || nombreDeBornePossedeALaSuiteJ1 >=3) System.out.println("Le joueur 1 à gagné");
			else System.out.println("Le joueur 2 à gagné");
			isPartieFinie = true;
		}
		return;
	}
	
	public static int getNbBornes() {
		return listBorne.size();
	}
	
	public static int getNumBorne(Borne borne) {
		return listBorne.indexOf(borne);
	}
	
	public static void setScoreCount(Borne borne, boolean priority) {
		int positionBorne = listBorne.indexOf(borne);
		if(priority) scoreCount[positionBorne] = "Joueur 1";
		else scoreCount[positionBorne] = "Joueur 2";

		System.out.println("\u001B[31mLa borne " + positionBorne + " a été remporté par \u001B[1;4;31m" + scoreCount[positionBorne] + "\u001B[0m"); //1;4;31 = gras/souligné/rouge
		
		checkEnd();
		return;
	}

	public static Borne getBorne(int numBorne) {
		return listBorne.get(numBorne);
	}

	public static void afficheJoueurAvecLePlusDeBornePossede() {
		int nbBorneJ1 = 0;
		int nbBorneJ2 = 0;
		for(int i = 0; i<scoreCount.length; i++) {
			if(("Joueur 1").equals(scoreCount[i])) nbBorneJ1 +=1;
			else if(("Joueur 2").equals(scoreCount[i])) nbBorneJ2 += 1;
		}
		
		if(nbBorneJ1 > nbBorneJ2) System.out.println("Joueur 1 gagne avec " + nbBorneJ1 + " bornes possédées, Joueur 2 perd avec " + nbBorneJ2 + " bornes possédées");
		else if(nbBorneJ1 < nbBorneJ2) System.out.println("Joueur 2 gagne avec " + nbBorneJ2 + " bornes possédées, Joueur 1 perd avec " + nbBorneJ1 + " bornes possédées");
		else {
			System.out.println("Egalité entre les 2 joueurs, chacun possèdent " + nbBorneJ1 + " bornes.");
		}
		return;
	}

	public static boolean hasCardAccessibleInBorneSomewhere(boolean j1or2) {
		for(Borne borne : listBorne) {
			//si la borne n'est pas vide du côté de joueur j1or2 ET que cette borne n'est pas pleine non plus, alors il y a des cartes de déjà posé et accessible.
			if(!borne.isBornEmpty(j1or2) && !borne.isBorneFull(j1or2)) {
				return true;
			}
		}
		
		return false;
	}
	
	public static boolean hasPlaceInBorneSomewhere(boolean j1or2) {
		for(Borne borne : listBorne) {
			if(!borne.isBorneFull(j1or2)) {
				return true;
			}
		}
		return false;
	}
	
	public static boolean hasTactiqueEffetBorneAccessibleInBorneSomewhere() {
		for(Borne borne : listBorne) {
			if(borne.getCarteTactiqueEffetBorne(0) != null && !borne.getBorneWon()) {
				return true;
			}
		}
		return false;
	}

	public static void addNewBorne() {
		listBorne.add(new Borne());
	}
	
	public static ArrayList<Borne> getListeBornes() {
	    return new ArrayList<Borne>(listBorne);
	}

	public static String[] getScoreCount() {
	    return scoreCount.clone();///Renvoie scoreCount a l'indentique
	}

	public static void restaurer(ArrayList<Borne> bornes,
	                             String[] scores,
	                             boolean partieFinie) {
	    listBorne = bornes;
	    scoreCount = scores;
	    isPartieFinie = partieFinie;
	}
	
	public static void setPartieFinie(boolean bool) {
	    isPartieFinie = bool;
	}
}

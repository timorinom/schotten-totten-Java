package schotten;

import java.util.*;

public class Frontiere {
	private static ArrayList<Borne> listBorne;
	private static String[] scoreCount; /*null=borneLibre, "Joueur 1"=Joueur1WinBorne, "Joueur 2"=Joueur2WinBorne*/
	private static boolean isPartieFinie=false;
	
	public static void createBorne() {
		listBorne = new ArrayList<Borne>();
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
			
			System.out.print("Borne " + i + " : ");
			
			if(listBorne.get(i).getBorneWon()) System.out.println("Borne remporté par : " + scoreCount[i]);			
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
			else System.out.println("Le joueur 1 à gagné");
			Partie.partiTerminee();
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

		System.out.println("\u001B[31mLa borne " + positionBorne + " a été remporté par " + scoreCount[positionBorne] + "\u001B[0m");
		
		checkEnd();
		return;
	}

	public static Borne getBorne(int numBorne) {
		return listBorne.get(numBorne);
	}
}

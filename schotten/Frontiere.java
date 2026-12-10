package schotten;

import java.util.*;

public class Frontiere {
	private static ArrayList<Borne> listBorne;
	private static int[] scoreCount; /*0=borneLibre, 1=Joueur1WinBorne, 2=Joueur2WinBorne*/
	
	public static void createBorne() {
		listBorne = new ArrayList<Borne>();
		for(int i=0; i<9; i++) {
			listBorne.add(new Borne());
		}
		scoreCount = new int[15];
		Arrays.fill(scoreCount, 0); //on remplit les cases du tableau de 0, aucun des 2 joueurs n'a gagné cette case encore.
		return;
	}
	
	public static void checkEnd() {
		int scoreJoueur1 = 0;
		int scoreJoueur2 = 0;
		int nombreDeBornePossedeALaSuiteJ1 = 0;
		int nombreDeBornePossedeALaSuiteJ2 = 0;
		
		for(int i=0; i<= scoreCount.length; i++) {
			if(scoreCount[i] == 1 && nombreDeBornePossedeALaSuiteJ2 < 3) {
				nombreDeBornePossedeALaSuiteJ2 = 0;
				nombreDeBornePossedeALaSuiteJ1 ++;
				scoreJoueur1 ++;
			}
			else if(scoreCount[i] == 2 && nombreDeBornePossedeALaSuiteJ1 < 3) {
				nombreDeBornePossedeALaSuiteJ1 = 0;
				nombreDeBornePossedeALaSuiteJ2 ++;
				scoreJoueur2++;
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
	}

	public static void setScoreCount(Borne borne, boolean priority) {
		int positionBorne = listBorne.indexOf(borne);
		
		if(priority) scoreCount[positionBorne] = 1;
		else scoreCount[positionBorne] = 2;
		
		checkEnd();
		
	}

	public static Borne getBorne(int numBorne) {
		return listBorne.get(numBorne);
	}
}

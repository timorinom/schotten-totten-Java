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
	
	public static void afficherBorne() {
		System.out.println("Affichage de l'ensemble du plateau de jeu :");
		for(int i=0; i< listBorne.size(); i++) {
			System.out.println("Borne numero " + i + " :");
			if(listBorne.get(i).sizeListJoueurOfBorne(true) != 0) {
				System.out.print("J1 : ");
				for(int j =0; j< listBorne.get(i).sizeListJoueurOfBorne(true); j++) {
					listBorne.get(i).getCarteListJoueur(true, j).afficherCarte();
				}
			}
			
			if(listBorne.get(i).sizeListTactiqueEffetBorne() != 0) {
				System.out.println("");
				System.out.print("Effet sur la Borne : ");
				
				for(int k = 0; k<listBorne.get(i).sizeListTactiqueEffetBorne(); k++) {
					listBorne.get(i).getCarteTactiqueEffetBorne(k).afficherCarte();
				}
			}
			
			if(listBorne.get(i).sizeListJoueurOfBorne(false) != 0) {
				System.out.println("");
				System.out.print("J2 : ");
				for(int j=0; j<listBorne.get(i).sizeListJoueurOfBorne(false); j++) {
					listBorne.get(i).getCarteListJoueur(false, j).afficherCarte();
				}
			}
			
			System.out.println("");
		}
	}
	
	public static void checkEnd() {
		int scoreJoueur1 = 0;
		int scoreJoueur2 = 0;
		int nombreDeBornePossedeALaSuiteJ1 = 0;
		int nombreDeBornePossedeALaSuiteJ2 = 0;
		
		for(int i=0; i< scoreCount.length; i++) {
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

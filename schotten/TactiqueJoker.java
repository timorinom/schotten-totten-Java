package schotten;
import java.awt.Color;
import java.util.Scanner;

public class TactiqueJoker implements TroupesElites{

	@Override
	public Object[] tactique() {
		//renvoyer d'abord le nombre puis la couleur, renvoyer les 2 obligatoirements.
		
		String color = "";
		int number = 0;
		Couleur couleur = null;
		
		while (couleur == null) {			
			try {
				System.out.println("Choisissez une couleur parmi : ROUGE, VERT, BLEU, MARRON, VIOLET, JAUNE");		
				color = Partie.scanner.nextLine();
			    couleur = Couleur.valueOf(color);
			    
			} catch (IllegalArgumentException e) {
			    System.out.println("Valeur invalide !");
			}
		}
		
		while (number == 0) {
			try {
				System.out.println("Choisissez un nombre de 1 à 9 compris");		
				number = Integer.parseInt(Partie.scanner.nextLine()); //transforme le résultat de l'input String en Int
				
				if(number < 1 || number > Number.values().length-1) {
					System.out.println("Valeur invalide !");
					number = 0;
				}
			} catch (Exception e) {
				System.out.println("Valeur invalide !");
			}			
		}
		
		
		return new Object[] {number, couleur};
	}
	
}

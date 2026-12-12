package schotten;

import javax.swing.DefaultRowSorter;

public class TactiqueJoker extends Carte implements TroupesElites{
	
	@Override
	public void afficherCarte() {
		System.out.print("[* | *] ");
	}
	
	public TactiqueJoker() {
		super(true);
	}
	
	@Override
	public Object[] tactique() {
		//renvoyer d'abord le nombre puis la couleur, renvoyer les 2 obligatoirements.
		
		String colorString = "";
		int numberInt = 0;
		Couleur couleur = null;
		
		while (couleur == null) {			
			try {
				System.out.println("Choisissez une couleur parmi : ROUGE, VERT, BLEU, MARRON, VIOLET, JAUNE pour votre carte Joker");		
				colorString = Partie.scanner.nextLine();
			    couleur = Couleur.valueOf(colorString.trim().toUpperCase());
			    
			} catch (IllegalArgumentException e) {
			    System.out.println("Valeur invalide !");
			}
		}
		
		while (numberInt == 0) {
			try {
				System.out.println("Choisissez un nombre de 1 à 9 compris pour votre carte Joker");		
				numberInt = Integer.parseInt(Partie.scanner.nextLine()); //transforme le résultat de l'input String en Int
				
				if(numberInt < 1 || numberInt > Number.values().length) {
					numberInt = 0;
					throw new Exception("le nombre choisit doit être entre 1 et 9");
				}
			} catch (Exception e) {
				if(e.getMessage() != null) System.out.println(e.getMessage());
				System.out.println("Valeur invalide !");
			}			
		}
		
		Number number = Number.values()[numberInt-1];
		return new Object[] {number, couleur};
	}
	
}

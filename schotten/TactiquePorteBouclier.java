package schotten;

public class TactiquePorteBouclier extends Carte implements TroupesElites {

	@Override
	public void afficherCarte() {
		System.out.print("[1/2/3 | *] ");
	}
	
	public TactiquePorteBouclier() {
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
				System.out.println("Choisissez une couleur parmi : ROUGE, VERT, BLEU, MARRON, VIOLET, JAUNE pour votre carte Porte Bouclier");		
				colorString = Partie.scanner.nextLine();
			    couleur = Couleur.valueOf(colorString.trim().toUpperCase());
			    
			} catch (IllegalArgumentException e) {
			    System.out.println("Valeur invalide !");
			}
		}
		
		while (numberInt == 0) {
			try {
				System.out.println("Choisissez un nombre de 1 à 3 compris pour votre carte Porte Bouclier");		
				numberInt = Integer.parseInt(Partie.scanner.nextLine()); //transforme le résultat de l'input String en Int
				
				if(numberInt < 1 || numberInt > 3) {
					
					numberInt = 0;
					throw new Exception("Le nombre doit être choisi parmi 1, 2, ou 3.");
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

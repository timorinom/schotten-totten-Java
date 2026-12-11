package schotten;

public class TactiqueEspion extends Carte implements TroupesElites{

	@Override
	public void afficherCarte() {
		System.out.print("[7 | *] ");
	}
	
	public TactiqueEspion() {
		super(true);
	}
	
	@Override
	public Object[] tactique() {
		//renvoyer d'abord le nombre puis la couleur, renvoyer les 2 obligatoirements.
		
		String colorString = "";
		Couleur couleur = null;
		
		while (couleur == null) {			
			try {
				System.out.println("Choisissez une couleur parmi : ROUGE, VERT, BLEU, MARRON, VIOLET, JAUNE pour votre carte Espion");		
				colorString = Partie.scanner.nextLine();
			    couleur = Couleur.valueOf(colorString.trim().toUpperCase());
			    
			} catch (IllegalArgumentException e) {
			    System.out.println("Valeur invalide !");
			}
		}
		
		Number number = Number.values()[6]; //équivaut à SEPT
		
		
		return new Object[] {number, couleur};
	}

}

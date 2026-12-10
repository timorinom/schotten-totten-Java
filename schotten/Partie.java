package schotten;

import java.util.*;

public class Partie {
	private static int nbOfBot = 0;
	private static ArrayList<Carte> extensions;
	private static Pioche pioche;
	private static ArrayList<Joueur> joueurs;
	private static boolean withTactique;
	
	//pas encore rajouter pour le moment
	private static boolean withVariante;
	
	public static Scanner scanner = new Scanner(System.in);
	
	private static void createPartie() {		int i = 0;
		while(i<1) {
			try {
				System.out.println("Bonjour et bienvenu pour cette partie de Shotten Totten réalisé en java");
		        System.out.println("Avant de commencer, voulez vous jouez contre une autre personne ? contre l'ordinateur ? ou encore laissez l'ordinateur s'affronter seul ?");
		        System.out.println("Répondez en entrant choix '0', '1', ou encore '2'.");
		        
		        nbOfBot = Integer.parseInt(scanner.nextLine());
		        if(nbOfBot < 0 || nbOfBot > 2) throw new Exception();
		        
		        System.out.println("Souhaitez vous jouer avec les cartes Tactiques ? ('oui' ou 'non')");
		        String withTactiqueString = scanner.nextLine();
		        if(withTactiqueString.equals("oui")) withTactique = true;
		        else if(withTactiqueString.equals("non")) withTactique = false;
		        else throw new Exception();
		        
		        
		        System.out.println("Souhaitez vous jouer avec les variantes créé spécialement pour vous ? ('oui' ou 'non')");
		        String withVarianteString = scanner.nextLine();
		        if(withVarianteString.equals("oui")) withVariante = true;
		        else if(withVarianteString.equals("non")) withVariante = false;
		        else throw new Exception();
		       
		        i+=1;
		        
		        
			} catch (Exception e) {
				System.out.println("Valeurs incorrect ! Recommencez !");
				}
		}
		pioche= new Pioche();
		
		joueurs = new ArrayList<Joueur>();
		switch (nbOfBot) {
		case 0: 
			joueurs.add(new Joueur(true, false)); //joueur 1 est  pas un bot
			joueurs.add(new Joueur(false, false)); // joueur 2 est  pas un bot
		
		case 1:
			joueurs.add(new Joueur(true, false)); // joueur 1 est pas un bot
			joueurs.add(new Joueur(false, true)); // joueur 2 est un bot
		case 2:
			joueurs.add(new Joueur(true, true)); // joueur 1 est un bot
			joueurs.add(new Joueur(false, true)); // joueur 2 est un bot
		}
		Frontiere.createBorne();
		
		joueurs.getFirst().jouer(joueurs.getLast());
		
	}
	
	public void addExtensions(Carte carte) {
		extensions.add(carte);
	}
	
	public void addJoueur(Joueur j) {
		joueurs.add(j);
	}
	
	public static boolean isPlayingWithTactique() {
		return withTactique;
	}
	
	public static void partiTerminee() {
		int i = 0;
		while(i<1) {
			try {
				System.out.println("Voulez vous jouer une nouvelle partie ? ('oui' ou 'non')");
				String withTactiqueString = scanner.nextLine();
		        if(withTactiqueString.equals("oui")) createPartie();
		        else if(withTactiqueString.equals("non")) System.exit(0);
		        else throw new Exception();
		        
		        i+=1;
				
			} catch (Exception e) {
				System.out.println("Valeurs incorrect, veuillez recomencer");
			}
		}
		
		
	}
	
	public static void main(String[] args) {

			createPartie();
			return;
	}
      


}

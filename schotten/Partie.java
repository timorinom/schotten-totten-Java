package schotten;

import java.util.*;

public class Partie {
	private static int nbOfBot = 0;
	private static ArrayList<Carte> extensions;
	private static ArrayList<Joueur> joueurs;
	private static boolean withTactique;
	
	public static Scanner scanner = new Scanner(System.in);
	
	private static void createPartie() {		boolean withVariante = false;
		
		
		int i = 0;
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
		Pioche.createPioches(withVariante);
		
		joueurs = new ArrayList<Joueur>();
		switch (nbOfBot) {
		
		case 0: 
			joueurs.add(new Joueur(true)); //joueur 1 est  pas un bot
			joueurs.add(new Joueur(false)); // joueur 2 est  pas un bot
			break;
		
		case 1:
			joueurs.add(new Joueur(true)); // joueur 1 est pas un bot
			Strategie strat = strategieAleatoire();
			joueurs.add(new BotIA(false,strat)); // joueur 2 est un bot
			///System.out.println("Votre adversaire joue avec la Strategie "+strat.getNom());
			break;
			
		case 2:
			Strategie strat1 = strategieAleatoire();
			Strategie strat2 = strategieAleatoire();
			joueurs.add(new BotIA(true, strat1)); // joueur 1 est un bot
			joueurs.add(new BotIA(false,strat2)); // joueur 2 est un bot
			System.out.println("Bot1 joue avec la Strategie "+strat1.getNom());
			System.out.println("Bot2 joue avec la Strategie "+strat2.getNom());
			break;
		}
		Frontiere.createBorne();
		Joueur j1 = joueurs.get(0);
		Joueur j2 = joueurs.get(1);
		while(!Frontiere.isPartieFinie()) {
			boolean j1AJoue = j1.jouerTour();
			if(Frontiere.isPartieFinie()) break;
			boolean j2AJoue = j2.jouerTour();
			if(!j1AJoue && !j2AJoue) {
				System.out.println("Plus aucun coup possible pour les 2 joueurs : fin de la partie.");
				Frontiere.afficheJoueurAvecLePlusDeBornePossede();
				break;
			}
		}
		partiTerminee();
		//joueurs.getFirst().jouer(joueurs.getLast()); (on evite la recurcivite de celle ci)
		
	}
	
	private static Strategie strategieAleatoire() {
		Strategie[] choix = { new StratSuite(), new StratBrelan(), new StratCouleur() };
		return choix[new Random().nextInt(choix.length)];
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
	
	public static int getNbTactiquePlayedOtherPlayer(boolean j1or2) {
		if(j1or2) return joueurs.get(1).getNbTactiquePlayed();
		else return joueurs.get(0).getNbTactiquePlayed();
	}
	
	public static void main(String[] args) {

			createPartie();
			return;
	}
      
	

}

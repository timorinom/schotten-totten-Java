package schotten;

import java.util.*;
import java.io.*;

public class Partie {
	private static int nbBot = 0;
	private static ArrayList<Carte> extensions;
	private static ArrayList<Joueur> joueurs;
	private static boolean withTactique;
	private static int joueurCourant = 0;
	
	public static Scanner scanner = new Scanner(System.in);
	
	// Etat des tours
	private static boolean j1AJoue = false;
	private static boolean j2AJoue = false;

	private static final String SAVE_FILE = "save.ser";
	
	private static void createPartie() {		boolean withVariante = false;
		
		
		int i = 0;
		while(i<1) {
			try {
				System.out.println("Bonjour et bienvenu pour cette partie de Shotten Totten réalisé en java");
		        System.out.println("Avant de commencer, voulez vous jouez contre une autre personne ? contre l'ordinateur ? ou encore laissez l'ordinateur s'affronter seul ?");
		        System.out.println("Répondez en entrant choix '0', '1', ou encore '2'.");
		        
		        nbBot = Integer.parseInt(scanner.nextLine());
		        if(nbBot < 0 || nbBot > 2) throw new Exception();
		        
		        
		        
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
		switch (nbBot) {
		
		case 0: 
			joueurs.add(new Joueur(true)); //joueur 1 est  pas un bot
			joueurs.add(new Joueur(false)); // joueur 2 est  pas un bot
			break;
		
		case 1:
			joueurs.add(new Joueur(true)); // joueur 1 est pas un bot
			Strategie strat = strategieAleatoire();
			joueurs.add(new BotIA(false,strat)); // joueur 2 est un bot
			System.out.println("Votre adversaire joue avec la Strategie "+strat.getNom());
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
		//Joueur j1 = joueurs.get(0);
		//Joueur j2 = joueurs.get(1);
		jouerPartie();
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
	
	public static int getNbTactiquePlayed(boolean j1or2) {
		if(j1or2) return joueurs.get(0).getNbTactiquePlayed();
		else return joueurs.get(1).getNbTactiquePlayed();
	}
      
	public static void sauvegarder() {
	    SauvegardePartie save = new SauvegardePartie(joueurs, withTactique, nbBot, joueurCourant, j1AJoue, j2AJoue);

	    try (ObjectOutputStream oos = new ObjectOutputStream(
	            new FileOutputStream(SAVE_FILE))) {
	        oos.writeObject(save);
	        System.out.println("Partie sauvegardée avec succès !");
	    } catch (IOException e) {
	        System.out.println("Erreur lors de la sauvegarde : " + e.getMessage());
	    }
	}

	public static boolean load() {
	    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SAVE_FILE))) {
	        SauvegardePartie save = (SauvegardePartie) ois.readObject();
	        save.restaurerPartie();
	        System.out.println("Partie chargée avec succès !");
	        return true;
	    } catch (IOException | ClassNotFoundException e) {
	        System.out.println("Erreur lors du chargement : "
	                           + e.getMessage());
	        return false;
	    }
	}
	public static void setJoueurs(ArrayList<Joueur> j) {
	    joueurs = j;
	}

	public static void setWithTactique(boolean b) {
	    withTactique = b;
	}

	public static void setNbBot(int n) {
	    nbBot = n;
	}

	public static void setJoueurCourant(int n) {
	    joueurCourant = n;
	}

	public static void setJ1AJoue(boolean b) {
	    j1AJoue = b;
	}

	public static void setJ2AJoue(boolean b) {
	    j2AJoue = b;
	}
	

	private static void jouerPartie() {
	    while (!Frontiere.isPartieFinie()) {
	    	Joueur joueur = joueurs.get(joueurCourant);
	        boolean aJoue = joueur.jouerTour();
	        
	        if (joueurCourant == 0) {
	            j1AJoue = aJoue;
	            joueurCourant = 1;
	            
	        } else {
	            j2AJoue = aJoue;
	            joueurCourant = 0;
	            if (!j1AJoue && !j2AJoue) {
	                System.out.println(
	                    "Plus aucun coup possible pour les 2 joueurs."
	                );
	                Frontiere.afficheJoueurAvecLePlusDeBornePossede();
	                break;
	            }
	        }
	        if (Frontiere.isPartieFinie()) {
	            break;
	        }
	        ///Comme les deux joueurs ont termine leur tour;
	        j1AJoue = false;
	        j2AJoue=false;
	        
	        if(Frontiere.isPartieFinie()) {
	            break;
	        }
	    	// Proposition de sauvegarder apres chaque tour
	        if(joueurs.get(joueurCourant) instanceof BotIA) {
	        	boolean hasDecide = false;
	        	while(!hasDecide) {
	        		try {
	        			System.out.println("Voulez-vous sauvegarder la partie ? (oui/non)");
	    		        String choix = scanner.nextLine().trim();
	    		        
	    		        if (choix.equalsIgnoreCase("oui")) {
	    		            sauvegarder();
	    		            System.out.println("Voulez-vous arrêter de jouer? (oui/non)");
	    		            choix = scanner.nextLine().trim();
	    		            if (choix.equalsIgnoreCase("oui")) {
	    			            System.out.println("Vous quittez le jeu, relancer le jeu à partir de la sauvegarde quand vous voulez recommencer.");
	    			            System.exit(0);
	    		            }
	    		            hasDecide = true;
	    		        }
	    		        else if(choix.equalsIgnoreCase("non")) {
	    		        	hasDecide = true;
	    		        }
					} catch (Exception e) {
						System.out.println("Valeur incorrect, essayer entre 'oui' et 'non'.");
					}
	        	}
	        	
	        }   
	    }
	}

	public static void main(String[] args) {
		
	    boolean choiceMade = false;
	    
	    while(!choiceMade) {
	    	try {
	    		System.out.println("1. Nouvelle partie");
	    	    System.out.println("2. Reprendre une sauvegarde");
	    		String choix = scanner.nextLine();

	    	    if(choix.equals("1")) {
	    	        createPartie();
	    	        joueurCourant = 0;
	    	        j1AJoue = false;
	    	        j2AJoue = false;
	    	        choiceMade = true;
	    	    }
	    	    else if(choix.equals("2")) {
	    	        if(!load()) throw new Exception("Impossible de charger la partie.");
	    	        else choiceMade = true;
	    	    }
			} catch (Exception e) {
				// TODO: handle exception
			}
	    }
	    

	    jouerPartie();
	    partiTerminee();
	}

}

package schotten;
import java.util.*;

public class Pioche {
	private static LinkedList<Carte> piocheClan;
	public static final int nCartes=Number.values().length*Couleur.values().length+ 9; //nombre de carte Totale
	private static LinkedList<Carte> piocheTactique;
	
	public Pioche() {
		piocheClan= new LinkedList<Carte>(); ///On peut debattre si on veut ajouter CarteClan comme un type de LinkedList directement
		Number[] n=Number.values(); // ici values renvoie un tableau de Number
		Couleur[] c=Couleur.values(); // ici values renvoie un tableau de Couleur
		for(int i=0 ; i < n.length; i++){
			for(int j=0 ; j < c.length ; j++){
				Carte carte = new CarteClan(n[i] , c[j] );
				// on ajoute cette carte au tas de cartes
				piocheClan.add(carte);
			}
		}
		
		
		piocheTactique=new LinkedList<Carte>();
		
		Carte carte = new TactiqueEspion();
		piocheTactique.add(carte);
		
		carte = new TactiqueJoker();
		piocheTactique.add(carte);
		
		carte = new TactiqueJoker();
		piocheTactique.add(carte);
		
		carte = new TactiquePorteBouclier();
		piocheTactique.add(carte);
		
		carte = new TactiqueEffetBorne(false);
		piocheTactique.add(carte);
		
		carte = new TactiqueEffetBorne(true);
		piocheTactique.add(carte);
		
		carte = new TactiqueBanshee();
		piocheTactique.add(carte);
		
		carte = new TactiqueStratege();
		piocheTactique.add(carte);
		
		carte = new TactiqueTraitre();
		piocheTactique.add(carte);
		
		carte = new ChasseurDeTete();
		piocheTactique.add(carte);
		//Ok c'est bon il  ya les 9.
		
		shuffle();
		return;
		
	}
	
	
	//vérification avant effectuer par le joueur pour s'assurer qu'il y a encore des cartes dans la pioche.
	public static Carte getCarteClan() {
		System.out.println("Il reste " + piocheClan.size() + " cartes dans la pioche Clan");
		return piocheClan.pollLast();
	}
	
	//vérification avant effectuer par le joueur pour s'assurer qu'il y a encore des cartes dans la pioche.
	public static Carte getCarteTactique() {
		return piocheTactique.pollLast();
	}
	
	public static boolean isPiocheClanEmpty() {
		return piocheClan.size() == 0;
	}
	
	public static boolean isPiocheTactiqueEmpty() {
		return piocheTactique.size() == 0;
	}
	
	public static void shuffle() {
		Collections.shuffle(piocheClan);
		Collections.shuffle(piocheTactique);
		return;
	}
}

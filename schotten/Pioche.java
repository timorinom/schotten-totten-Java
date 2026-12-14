package schotten;
import java.util.*;

public class Pioche {
	private static LinkedList<Carte> piocheClan;
	public static final int nCartes=Number.values().length*Couleur.values().length+ 10; //nombre de carte Totale
	private static LinkedList<Carte> piocheTactique;
	
	public static void createPioches(boolean withVariante) {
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
		if(Partie.isPlayingWithTactique()) {
			
			/*piocheTactique.add(new TactiqueEspion());
			
			piocheTactique.add(new TactiqueJoker());
			
			piocheTactique.add(new TactiqueJoker());
			
			piocheTactique.add(new TactiquePorteBouclier());
			*/
			piocheTactique.add(new TactiqueColinMaillard());
			/*
			piocheTactique.add(new TactiqueBatailleDeBoue());
			
			piocheTactique.add(new TactiqueBanshee());
			
			piocheTactique.add(new TactiqueStratege());
			
			piocheTactique.add(new TactiqueTraitre());
			
			piocheTactique.add(new ChasseurDeTete());
		*/}
		if(withVariante) {
			piocheTactique.add(new VarianteSukuna());
			
			piocheTactique.add(new VarianteSparrow());
			
			piocheTactique.add(new VarianteAegis()); 
		}
		

		shuffle();
		return;
		
	}
	
	
	//vérification avant effectuer par le joueur pour s'assurer qu'il y a encore des cartes dans la pioche.
	public static Carte getCarteClan() {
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
	
	public static LinkedList<Carte> getPiocheClan() {
	    return new LinkedList<Carte>(piocheClan);
	}

	public static LinkedList<Carte> getPiocheTactique() {
	    return new LinkedList<Carte>(piocheTactique);
	}

	public static void restaurer(LinkedList<Carte> clan,
	                             LinkedList<Carte> tactique) {
	    piocheClan = clan;
	    piocheTactique = tactique;
	}
}

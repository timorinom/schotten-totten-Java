package schotten;
import java.util.*;

public class Pioche {
	private LinkedList<Carte> piocheClan;
	public static final int nCartes=Number.values().length*Couleur.values().length+ 10;
	private LinkedList<Carte> piocheTactique;
	
	public Pioche() {
		this.piocheClan= new LinkedList<Carte>(); ///On peut debattre si on veut ajouter CarteClan comme un type de LinkedList directement
		Number[] n=Number.values(); // ici values renvoie un tableau de Number
		Couleur[] c=Couleur.values(); // ici values renvoie un tableau de Couleur
		for(int i=0 ; i < n.length; i++){
			for(int j=0 ; j < c.length ; j++){
				Carte carte = new CarteClan(n[i] , c[j] );
				// on ajoute cette carte au tas de cartes
				this.piocheClan.add(carte);
			}
		}
		this.piocheTactique=new LinkedList<Carte>(); ///On peut debattre si on veut ajouter CarteTactique comme un type de LinkedList directement
		///Carte carte = new CarteTactique ///Creation et ajout de chaque carte tactique!!!!!!!
	}
	
}

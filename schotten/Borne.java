package schotten;

import java.lang.foreign.ValueLayout;
import java.util.*;

public class Borne {
	private ArrayList<Carte> listJoueur1;
	private ArrayList<Carte> listJoueur2;
	private ArrayList<TactiqueEffetBorne> listTactiqueEffetBorne;
	private boolean borneWon= false;
	
	public Borne() {
		this.listJoueur1 = null;
		this.listJoueur2 = null;
		this.listTactiqueEffetBorne = null;
		this.borneWon = false;
	}
	
	public void isWon(Joueur j) {
		///Gere lorsque la borne courante est gagnee (verifies qui gagne et tout en appelant priority)
		/// 
		if(!isBorneFull()) return;
		
		this.borneWon=true;
		
		Frontiere.setScoreCount(this, priority(j));
		
		return;
	}
	
	public boolean getBorneWon() {
		return borneWon;
	}
	
	public void addCarteToListCarte(Joueur j, Carte carte) {
		if(j.getNumJoueur() == 1) listJoueur1.add(carte);
		else listJoueur2.add(carte);
	}
	
	public void removeCarteToListJoueur(Joueur j, Carte carte) {
		if(j.getNumJoueur() == 1) listJoueur1.remove(carte);
		else listJoueur2.remove(carte);
	}

	
	public boolean priority(Joueur j) {
		/*true si le joueur j a la priorite, false si le joueur opposant a la priorite*/
		/*Une personne a la priorite si ce n'est pas la derniere personne qui a pose la carte*/
		int puissanceJ1 = 0;
		int puissanceJ2 = 0;
		
		//modifier les différentes carte joker avant les comparaisons
		for(Carte carte : listJoueur1) {
			if(carte.getIsTactique()) {
				System.out.println("Joueur 1");
				Object[] newValueCarte = ((TroupesElites) carte).tactique();
				listJoueur1.add(new CarteClan( ((Number) newValueCarte[0]) , ((Couleur) newValueCarte[1]) ) );
				listJoueur1.remove(carte);
			}
		}
		
		for(Carte carte : listJoueur2) {
			if(carte.getIsTactique()) {
				System.out.println("Joueur 1");
				Object[] newValueCarte = ((TroupesElites) carte).tactique();
				listJoueur2.add(new CarteClan( ((Number) newValueCarte[0]) , ((Couleur) newValueCarte[1]) ) );
				listJoueur2.remove(carte);
			}
		}
		
		//on compare les 2 listes en attribuant un nombre  de point à chaque fois.
		if(listTactiqueEffetBorne.size() == 0){
			if(brelan(listJoueur1)) puissanceJ1 += 4;
			else {
				if(suite(listJoueur1))puissanceJ1 +=2;
					
				if(couleur(listJoueur1)) puissanceJ1 += 3;		
			}
			if(brelan(listJoueur2)) puissanceJ2 += 4;
			else {
				if(suite(listJoueur2))puissanceJ2 +=2;
					
				if(couleur(listJoueur2)) puissanceJ2 += 3;		
			}
			
			if(puissanceJ1 < puissanceJ2) return false;
			else if(puissanceJ1 > puissanceJ2) return true;
			else return (somme(listJoueur1) > somme(listJoueur2));
			
		}
		else {
			
		}
		
		return true;
	}
	
	public int somme(ArrayList<Carte> listCartes) {
		int resulta = 0;
		
		for(Carte carte : listCartes)
		{
			//pour chaque Carte dans la listCartes, ajoute le nombre correspondant dans la classe fille CarteClan (besoin du cast donc).
			//toutes les cartes sont de types CarteClan car les tactiques sont modifiées avant dans la fonction qui appelle celle-ci 
			resulta += ((CarteClan) carte).getNumber().ordinal(); 
		}
			
		return resulta;
	}
	
	public boolean suite(ArrayList<Carte> listCartes) {
		HashSet<Integer> nombres = new HashSet<>();
		
		//On créer un Hashset d'int pour y mettre toutes les valeurs de nombres que l'on a de la list de carte
	    
		for (Carte carte : listCartes) {
	        nombres.add(((CarteClan) carte).getNumber().ordinal()); //oin rajoute les nomrbes dans le hashset
	    }

	    int min = Collections.min(nombres);
	    int max = Collections.max(nombres);
	    //on récupère le maximum et le minimum parmi ces nombres.
	    //on soustrait le nombre minimum au nombre max et on ajoute un, de cette manière, on devrait avoir pile le même nombre que celui du nombre
	    //de carte dans la liste si c'est une suite sans double, et ce, peut importe l'ordre des cartes.
	    return max - min + 1 == listCartes.size();
	}
	
	public boolean couleur(ArrayList<Carte> listCartes) {	
		
		for(int i=1; i<=listCartes.size(); i++)
		{
			//toutes les cartes sont de types CarteClan car les tactiques sont modifiées avant dans la fonction qui appelle celle-ci.
			
			//pour chaque Carte dans la listCartes, on compare la couleur actuelle avec la couleur de la carte précédente
			//(couleur de la classe fille CarteClan (besoin du cast donc)).
			// si 2 couleurs sont différentes, on renvoie false car la list n'est donc pas une couleur !
			if( ((CarteClan) listCartes.get(i)).getCouleur() != ((CarteClan) listCartes.get(i-1)).getCouleur()) return false;

		}
			
		return true;
	}
	
	public boolean brelan(ArrayList<Carte> listCartes) {
		
		for(int i=1; i<=listCartes.size(); i++)
		{
			//toutes les cartes sont de types CarteClan car les tactiques sont modifiées avant dans la fonction qui appelle celle-ci.
			//pour chaque Carte dans la listCartes, on compare le nombre actuelle avec le nombre de la carte précédente
			//(nombre de la classe fille CarteClan (besoin du cast donc)).
			// si 2 nombres sont différents, on renvoie false car la list n'est donc pas un brelan !
			
			if( ((CarteClan) listCartes.get(i)).getNumber().ordinal() != ((CarteClan) listCartes.get(i-1)).getNumber().ordinal()) return false;
		}
		return true;
	}
	
	
	
	public boolean isBorneFull(Joueur j) {
		int nombreCarteNecessaireBorneFull = 3;
		
		for(int i = 0; i < this.listTactiqueEffetBorne.size(); i++) {
			if(!this.listTactiqueEffetBorne.get(i).getIsColinMaillard()) { //si la carte tactique qui a un effet sur la borne n'est pas le colin Maillard, alors c'est la bataille de boue
				nombreCarteNecessaireBorneFull += 1; //il faut donc rajouter +1 au nombre de carte necessaire pour compléter cette borne.
			}
		}
		
		switch(j.getNumJoueur()) {
		case 1:
			return (this.listJoueur1.size() >= nombreCarteNecessaireBorneFull);
		case 2:
			return (this.listJoueur2.size() >= nombreCarteNecessaireBorneFull);
		default:
			return false;
		}
	}
	
	public boolean isBorneFull() {
		int nombreCarteNecessaireBorneFull = 3;
		
		for(int i = 0; i < this.listTactiqueEffetBorne.size(); i++) {
			if(!this.listTactiqueEffetBorne.get(i).getIsColinMaillard()) { //si la carte tactique qui a un effet sur la borne n'est pas le colin Maillard, alors c'est la bataille de boue
				nombreCarteNecessaireBorneFull += 1; //il faut donc rajouter +1 au nombre de carte necessaire pour compléter cette borne.
			}
		}
		return (this.listJoueur1.size()>= nombreCarteNecessaireBorneFull && this.listJoueur2.size()>= nombreCarteNecessaireBorneFull);
		//renvoie vrai si les 2 listes sont pleines, faux sinon.
	}
	
	
	
	
}

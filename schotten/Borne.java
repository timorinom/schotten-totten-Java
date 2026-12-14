package schotten;

import java.util.*;
import java.io.*;

public class Borne implements Serializable{
	private static final long serialVersionUID=1L;
	
	private ArrayList<Carte> listJoueur1;
	private ArrayList<Carte> listJoueur2;
	private ArrayList<TactiqueEffetBorne> listTactiqueEffetBorne;
	private boolean borneWon= false;
	
	public Borne() {
		this.listJoueur1 = new ArrayList<Carte>();
		this.listJoueur2 = new ArrayList<Carte>();
		this.listTactiqueEffetBorne = new ArrayList<TactiqueEffetBorne>();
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
	
	public void addCarteToListCarte(boolean j1or2, Carte carte) {
		if(j1or2) this.listJoueur1.add(carte);
		else this.listJoueur2.add(carte);
	}
	
	public void removeCarteFromListJoueur(boolean j1or2, Carte carte) {
		if(j1or2) listJoueur1.remove(carte);
		else listJoueur2.remove(carte);
	}

	public void addCarteToListTactiqueEffetBorne(TactiqueEffetBorne carteTactiqueEffetBorne) {
		this.listTactiqueEffetBorne.add(carteTactiqueEffetBorne);
	}
	
	public void removeCarteFromListTactiqueEffetBorne(TactiqueEffetBorne carteTactiqueEffetBorne) {
		this.listTactiqueEffetBorne.remove(carteTactiqueEffetBorne);
	}
	
	public boolean priority(Joueur j) {
		/*true si le joueur j a la priorite, false si le joueur opposant a la priorite*/
		/*Une personne a la priorite si ce n'est pas la derniere personne qui a pose la carte*/
		int puissanceJ1 = 0;
		int puissanceJ2 = 0;
		
		//modifier les différentes carte joker et autre avant les comparaisons
		ArrayList<Carte> nouvellesCartes = new ArrayList<>();
		Iterator<Carte> iterator = listJoueur1.iterator();
		while (iterator.hasNext()) {
		    Carte carte = iterator.next();
		    if (carte.getIsTactique()) {
		        System.out.println("Joueur 1");
		        Object[] newValueCarte = ((TroupesElites) carte).tactique();
		        nouvellesCartes.add(new CarteClan((Number) newValueCarte[0], (Couleur) newValueCarte[1]));
		        iterator.remove();
		    }
		}
		listJoueur1.addAll(nouvellesCartes);
		
		nouvellesCartes = new ArrayList<>();
		iterator = listJoueur2.iterator();
		while (iterator.hasNext()) {
		    Carte carte = iterator.next();
		    if (carte.getIsTactique()) {
		        System.out.println("Joueur 2");
		        Object[] newValueCarte = ((TroupesElites) carte).tactique();
		        nouvellesCartes.add(new CarteClan((Number) newValueCarte[0],(Couleur) newValueCarte[1]));
		        iterator.remove();
		    }
		}

		listJoueur2.addAll(nouvellesCartes);
		
		//on compare les 2 listes en attribuant un nombre  de point à chaque fois.
		//si il n'ya pas d'effet de carte tactique sur la borne OU si il n'y a pas le colin-Maillard mais potentiellement la bataille de boue
		boolean hasColinMaillard = false;
		for(Carte carte : this.listTactiqueEffetBorne) {
			if(carte instanceof TactiqueColinMaillard) hasColinMaillard = true;
		}
		
		if(!hasColinMaillard){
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
			else if(somme(listJoueur1) != somme(listJoueur2)) {
				return (somme(listJoueur1) > somme(listJoueur2));
			}
			//si les 2 sommes sont égales, les compositions aussi, renvoie le premier joueur qui a compléter la borne, donc pas j mais l'autre
			else return !j.getJoueur1or2();
			
		}
		//donc si il y a colin maillard :
		else {
			//si les 2 sommes ne sont pas égales
			if(somme(listJoueur1) != somme(listJoueur2)) {
				//renvoie vrai si joueur1 gagne, faux si joueur 2 gagne
				return (somme(listJoueur1) > somme(listJoueur2));
			}
			//si les 2 sommes sont égales, renvoie le premier joueur qui a compléter la borne, donc pas j mais l'autre
			else return !j.getJoueur1or2();
		}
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

		for(int i=1; i<listCartes.size(); i++)
		{
			//toutes les cartes sont de types CarteClan car les tactiques sont modifiées avant dans la fonction qui appelle celle-ci.
			
			//pour chaque Carte dans la listCartes, on compare la couleur actuelle avec la couleur de la carte précédente
			//(couleur de la classe fille CarteClan (besoin du cast donc)).
			// si 2 couleurs sont différentes, on renvoie false car la list n'est donc pas une couleur !
			
			if( ((CarteClan) listCartes.get(i)).getCouleur() != ((CarteClan) listCartes.get(i-1)).getCouleur()) {
				return false;
			}

		}

		return true;
	}
	
	public boolean brelan(ArrayList<Carte> listCartes) {
		for(int i=1; i<listCartes.size(); i++)
		{
			//toutes les cartes sont de types CarteClan car les tactiques sont modifiées avant dans la fonction qui appelle celle-ci.
			//pour chaque Carte dans la listCartes, on compare le nombre actuelle avec le nombre de la carte précédente
			//(nombre de la classe fille CarteClan (besoin du cast donc)).
			// si 2 nombres sont différents, on renvoie false car la list n'est donc pas un brelan !
			
			if( ((CarteClan) listCartes.get(i)).getNumber().ordinal() != ((CarteClan) listCartes.get(i-1)).getNumber().ordinal()) {
				return false;
			}
		}

		return true;
	}
	
	public boolean isBorneFull(boolean j1or2) {
		int nombreCarteNecessaireBorneFull = 3;
		
		for(Carte carte : this.listTactiqueEffetBorne) {
			if(carte instanceof TactiqueBatailleDeBoue) nombreCarteNecessaireBorneFull += 1; //il faut donc rajouter +1 au nombre de carte necessaire pour compléter cette borne.
		}
		
		if(j1or2) return (this.listJoueur1.size() >= nombreCarteNecessaireBorneFull);
		else return (this.listJoueur2.size() >= nombreCarteNecessaireBorneFull);
	}
	
	//a supprimer et garder que celle d'au dessus qui fait pareil
	public boolean isBorneFull() {
		int nombreCarteNecessaireBorneFull = 3;
		
		for(Carte carte : this.listTactiqueEffetBorne) {
			if(carte instanceof TactiqueBatailleDeBoue) nombreCarteNecessaireBorneFull += 1; //il faut donc rajouter +1 au nombre de carte necessaire pour compléter cette borne.
		}
		
		return (this.listJoueur1.size()>= nombreCarteNecessaireBorneFull && this.listJoueur2.size()>= nombreCarteNecessaireBorneFull);
		//renvoie vrai si les 2 listes sont pleines, faux sinon.
	}
	
	public Carte getCarteListJoueur(boolean j1or2, int i) {
		if(j1or2) return this.listJoueur1.get(i);
		else return this.listJoueur2.get(i);
	}
	
	public TactiqueEffetBorne getCarteTactiqueEffetBorne(int i) {
		if(this.listTactiqueEffetBorne.isEmpty()) return null;
		return this.listTactiqueEffetBorne.get(i);
	}
	
	public boolean isBornEmpty(boolean j1or2) {
		if(j1or2) return this.listJoueur1.size() == 0;
		else return this.listJoueur2.size()==0;
	}
	
	public void afficherBorne() {
		
		System.out.print("J1 : ");
		for(int i =0; i< this.listJoueur1.size(); i++) {
			this.listJoueur1.get(i).afficherCarte();
		}
	
		System.out.println("");
			
		System.out.print("Effet sur la Borne : ");
	
		for(int i = 0; i < this.listTactiqueEffetBorne.size(); i++) {
			this.listTactiqueEffetBorne.get(i).afficherCarte();
		}
		
		
		System.out.println("");
			
		System.out.print("J2 : ");
		
		for(int i =0; i< this.listJoueur2.size(); i++) {
			this.listJoueur2.get(i).afficherCarte();
		}
		System.out.println("");
	
		
	}

	public void inverseListCard() {
		ArrayList<Carte> tempList = this.listJoueur1;
		this.listJoueur1 = this.listJoueur2;
		this.listJoueur2 = tempList;
		return;
	}
	
	public ArrayList<TactiqueEffetBorne> getBorneEffects(){
		return this.listTactiqueEffetBorne;
	}
	
	public ArrayList<Carte> getBorneCards(boolean j1or2){
		if (j1or2) {
			return this.listJoueur1;
		}
		else {
			return this.listJoueur2;
		}
	}
}

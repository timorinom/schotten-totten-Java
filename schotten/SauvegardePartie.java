package schotten;

import java.io.*;
import java.util.*;

public class SauvegardePartie implements Serializable{
	private static final long serialVersionUID=1L;
	
	private ArrayList<Joueur> joueurs;
	private ArrayList<Borne> bornes;
	private String[] scores;
	private LinkedList<Carte> piocheClan;
	private LinkedList<Carte> piocheTactique;
	private boolean withTactique;
	private int nbBot;
	private boolean partieFinie;
	private int joueurCourant;
	
	///Savoir qui a joue en dernier
	private boolean j1AJoue;
	private boolean j2AJoue;
	
	public SauvegardePartie(ArrayList<Joueur> joueurs,
			boolean withTactique, 
			int nbBot,
            int joueurCourant,
            boolean j1AJoue,
            boolean j2AJoue) {

		this.joueurs = joueurs;
		this.withTactique = withTactique;
		this.nbBot = nbBot;
		this.joueurCourant = joueurCourant;
		
		this.j1AJoue = j1AJoue;
		this.j2AJoue = j2AJoue;
		
		this.bornes = Frontiere.getListeBornes();
		this.scores = Frontiere.getScoreCount();
		this.partieFinie = Frontiere.isPartieFinie();
		
		this.piocheClan = Pioche.getPiocheClan();
		this.piocheTactique = Pioche.getPiocheTactique();
	}
	
	public void restaurerPartie() {
	
		Partie.setJoueurs(joueurs);
		Partie.setWithTactique(withTactique);
		Partie.setNbBot(nbBot);
		Partie.setJoueurCourant(joueurCourant);
		
		Partie.setJ1AJoue(j1AJoue);
		Partie.setJ2AJoue(j2AJoue);
		
		Frontiere.restaurer(bornes, scores, partieFinie);
		
		Pioche.restaurer(piocheClan, piocheTactique);
		}
	}

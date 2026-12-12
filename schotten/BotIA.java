package schotten;

public class BotIA extends Joueur {
	private final Strategie strat; //choisi une fois en debut de partie
	
	public BotIA(boolean j1or2, Strategie strat) {
		super(j1or2);
		this.strat=strat;
	}
	
	@Override
	protected Carte choisirCarte() {
		return strat.choisirCarte(this);
	}
	
	@Override
	protected Borne choisirBorne(Carte carte) {
		return strat.choisirBorne(this, carte);
	}
	
	@Override 
	protected boolean choisirPioche() {
		return strat.choisirPiocheClan(this);
	}
}

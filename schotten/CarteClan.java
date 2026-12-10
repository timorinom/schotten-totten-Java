package schotten;


public class CarteClan extends Carte {
	private Couleur couleur;
	private Number num;
	
	public CarteClan(Number n,Couleur c) {
		super(false);
		this.couleur=c;
		this.num=n;
	}
	
	public Couleur getCouleur() {
		return this.couleur;
	}
	
	public Number getNumber() {
		return this.num;
	}
	
	@Override
	public void afficherCarte() {
		System.out.print("[" + this.num + " | " + this.couleur + "] ");
	}
}

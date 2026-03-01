import java.time.LocalDate;

class ProduitConsommable extends Produit {
	
	ProduitConsommable (int id, String nom, float prix, LocalDate dateExpiration) throws Exception
	{
		super(id, nom, prix);
		this.dateExpiration = dateExpiration;
	}
	
	void afficher()
	{
		super.afficher();
		System.out.println(" date expiration : " + dateExpiration);
	}
	private LocalDate dateExpiration;
}

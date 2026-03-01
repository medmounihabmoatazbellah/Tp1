
class Produit {
	
	Produit (int id, String nom, float prix)  throws Exception
	{
		if (prix < 0)
		{
			throw new PrixNegatifException("prix est negatif");
		}
		else
		{
			this.id = id;
			this.nom = nom;
			this.prix = prix;
		}
	}
	
	int getId()
	{
		return this.id;
	}
	
	String getNom()
	{
		return this.nom;
	}
	
	float getPrix()
	{
		return this.prix;
	}
	
	void setId(int id)
	{
		this.id = id;
	}
	
	void setNom(String nom)
	{
		this.nom = nom;
	}
	
	void setPrix(float prix)
	{
		this.prix = prix;
	}
	
	void afficher()
	{
		System.out.println("id : " + this.id + " nom : " + this.nom + " prix : " + this.prix);
	}
	
	private int id;
	private String nom;
	private float prix;
}

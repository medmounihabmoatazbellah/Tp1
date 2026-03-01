import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Tp1 
{
	
    public static void main(String[] args) throws Exception 
    {
        List<Produit> Produits = new ArrayList<>();

    	try
    	{
            Produit p1 = new Produit(1, "telephone", 1200);
            Produits.add(p1);
    	}
    	catch (PrixNegatifException e)
    	{
    		System.out.println(e.getMessage());
    	}
    	
    	try
    	{
            Produit p2 = new Produit(2, "tablet", 1500);
            Produits.add(p2);

    	}
    	catch (PrixNegatifException e)
    	{
    		System.out.println(e.getMessage());
    	}
    	
    	try
    	{
    		Produit p3 = new Produit(3, "ecran", 1000);
            Produits.add(p3);
    	}
    	catch (PrixNegatifException e)
    	{
    		System.out.println(e.getMessage());
    	}

    	try
    	{
    		ProduitConsommable pc1 = new ProduitConsommable(5, "lait", 100, LocalDate.of(2025, 2, 20));
            Produits.add(pc1);
    	}
    	catch (PrixNegatifException e)
    	{
    		System.out.println(e.getMessage());
    	}
    	
    	try
    	{
    		ProduitConsommable pc2 = new ProduitConsommable(6, "jus", 80, LocalDate.of(2025, 2, 25));
            Produits.add(pc2);
    	}
    	catch (PrixNegatifException e)
    	{
    		System.out.println(e.getMessage());
    	}
    	
    	try
    	{
    		ProduitConsommable pc3 = new ProduitConsommable(7, "coffee", 90, LocalDate.of(2025, 2, 16));
            Produits.add(pc3);
    	}
    	catch (PrixNegatifException e)
    	{
    		System.out.println(e.getMessage());
    	}
        
        Produits.sort(Comparator.comparing(Produit::getPrix));
        
        System.out.println("Produits : \n");
        for (Produit Produit : Produits) {
        	Produit.afficher();
        	System.out.println();
        }
        
        try 
        {
        	BufferedWriter writer = new BufferedWriter(new FileWriter("produits.txt"));
        	for (Produit p : Produits) 
        	{
        		writer.write(p.getId() + ", " + p.getNom() + ", " + p.getPrix() + "\n");
        	}
        	writer.close();
    	} catch (IOException e) {
    		System.out.println("Erreur d'écriture dans le fichier");
    	}
        
    	List<Produit> ProduitsFile = new ArrayList<>();

        try 
        {
        	BufferedReader reader = new BufferedReader(new FileReader("produits.txt"));
        	String p;
        	String part[];
            while ((p = reader.readLine()) != null) {
            	part = p.split(", ");
            	ProduitsFile.add(new Produit(Integer.parseInt(part[0]), part[1], Float.parseFloat(part[2])));
            }
        	reader.close();
    	} catch (IOException e) {
    		System.out.println("Erreur d'écriture dans le fichier");
    	}
    }
}

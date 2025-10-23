public class Magasine {
    private int id;
    private String adresse;
    private final int capacite = 50;
    private Produit[] produits;
    private int nombreProduits;
    private static int totalProduits = 0;

    // Constructeur
    public Magasine(int id, String adresse) {
        this.id = id;
        this.adresse = adresse;
        this.produits = new Produit[capacite];
        this.nombreProduits = 0;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getAdresse() {
        return adresse;
    }

    public int getNombreProduits() {
        return nombreProduits;
    }

    public static int getTotalProduits() {
        return totalProduits;
    }

    // Méthode pour ajouter un produit
    public boolean ajouterProduit(Produit p) {
        if (nombreProduits < capacite) {
            produits[nombreProduits] = p;
            nombreProduits++;
            totalProduits++;
            return true;
        } else {
            System.out.println("⚠️ Magasin plein !");
            return false;
        }
    }

    // Méthode pour supprimer un produit par libellé
    public boolean supprimerProduit(String libelle) {
        for (int i = 0; i < nombreProduits; i++) {
            if (produits[i].getLibelle().equalsIgnoreCase(libelle)) {
                produits[i] = produits[nombreProduits - 1]; // remplace par le dernier produit
                produits[nombreProduits - 1] = null;
                nombreProduits--;
                totalProduits--;
                return true;
            }
        }
        System.out.println("Produit introuvable !");
        return false;
    }

    // Méthode d’affichage
    public void afficherCaracteristiques() {
        System.out.println("Magasin ID: " + id);
        System.out.println(" Adresse: " + adresse);
        System.out.println(" Capacité: " + capacite);
        System.out.println("Nombre de produits: " + nombreProduits);
        System.out.println("Produits disponibles :");

        for (int i = 0; i < nombreProduits; i++) {
            System.out.println("- " + produits[i].getLibelle() + " (" + produits[i].getPrix() + " DT)");
        }

        System.out.println("Total global de produits (tous magasins) : " + totalProduits);
    }
}



public class Main {
    public static void main(String[] args) {
        Produit p1 = new Produit("Lait", 1.5);
        Produit p2 = new Produit("Pain", 0.5);

        Magasine m1 = new Magasine(1, "Centre-ville");
        m1.ajouterProduit(p1);
        m1.ajouterProduit(p2);

        m1.afficherCaracteristiques();
        System.out.println("Total produits dans tous les magasins : " + Magasine.getTotalProduits());
    }
}
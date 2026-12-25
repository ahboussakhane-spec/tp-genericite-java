package ecommerce;

public class Main {

    public static void main(String[] args) {
        // Partie 3 : les variables sont déclarées avec l'interface générique.
        // (Partie 2 : RepositoryMemoire<Produit> produits = new RepositoryMemoire<>();)
        Repository<Produit> produits = new RepositoryMemoire<>();
        Repository<Client> clients = new RepositoryMemoire<>();
        Repository<Commande> commandes = new RepositoryMemoire<>();

        // 1. Ajouter trois produits
        produits.ajouter(new Produit(1, "Ordinateur portable", 8500));
        produits.ajouter(new Produit(2, "Écran", 1500));
        produits.ajouter(new Produit(3, "Clavier", 250));

        // 2. Ajouter deux clients
        clients.ajouter(new Client(1, "Ahmed", "ahmed@example.com"));
        clients.ajouter(new Client(2, "Sara", "sara@example.com"));

        // 3. Ajouter deux commandes
        commandes.ajouter(new Commande(1, 8500));
        commandes.ajouter(new Commande(2, 1750));

        // 4. Afficher les différentes listes
        System.out.println("Liste des produits");
        AffichageUtils.afficherListe(produits.trouverTous());

        System.out.println("\nListe des clients");
        AffichageUtils.afficherListe(clients.trouverTous());

        System.out.println("\nListe des commandes");
        AffichageUtils.afficherListe(commandes.trouverTous());

        // 5. Rechercher un produit par son identifiant
        Produit produit = produits.rechercherParId(2);
        if (produit != null) {
            System.out.println("\nProduit trouvé : " + produit.getNom());
        } else {
            System.out.println("\nProduit introuvable.");
        }

        // 6. Supprimer un client et afficher la liste actualisée
        clients.supprimer(1);
        if (clients.rechercherParId(1) == null) {
            System.out.println("\nClient supprimé avec succès.");
        }
        System.out.println("\nListe des clients actualisée");
        AffichageUtils.afficherListe(clients.trouverTous());

        // Recherche et suppression sur les autres instances (Partie 2)
        System.out.println("\nTests complémentaires");
        System.out.println("Client n°2 : " + clients.rechercherParId(2));
        System.out.println("Commande n°2 : " + commandes.rechercherParId(2));
        System.out.println("Produit n°99 : " + produits.rechercherParId(99));
        produits.supprimer(3);
        System.out.println("Produits après suppression du n°3 : " + produits.trouverTous());
        commandes.supprimer(1);
        System.out.println("Commandes après suppression de la n°1 : " + commandes.trouverTous());

        // 7. Ajouter un client dans le repository des produits : NE COMPILE PAS
        // produits.ajouter(new Client(3, "Yassine", "yassine@example.com"));
        //
        // Erreur : incompatible types: Client cannot be converted to Produit
        //
        // Explication : produits est de type Repository<Produit>, donc T vaut Produit
        // et la méthode attend un Produit : ajouter(Produit element). Client et Produit
        // héritent tous les deux de Entite, mais un Client n'est pas un Produit.
        // La généricité détecte donc l'erreur dès la compilation, et non à l'exécution.
    }
}

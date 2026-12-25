# TP Java – La généricité

Gestion de produits, clients et commandes avec un repository générique.

- `Entite`, `Produit`, `Client`, `Commande` : classes métier
- `Repository<T>` : interface générique
- `RepositoryMemoire<T extends Entite>` : implémentation avec `ArrayList<T>`
- `AffichageUtils` : méthode statique générique `afficherListe`
- `Main` : tests (la question 7 est expliquée en commentaire)

## Exécution (testé avec Java 21)

```bash
javac -encoding UTF-8 -d out src/ecommerce/*.java
java -cp out ecommerce.Main
```

package ecommerce;

import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation en mémoire du repository.
 * La contrainte "T extends Entite" n'accepte que Entite et ses sous-classes,
 * ce qui permet d'appeler getId() sur chaque élément.
 */
public class RepositoryMemoire<T extends Entite> implements Repository<T> {
    private final ArrayList<T> elements = new ArrayList<>();

    @Override
    public void ajouter(T element) {
        elements.add(element);
    }

    /** Retourne l'élément correspondant, ou null s'il n'existe pas. */
    @Override
    public T rechercherParId(int id) {
        for (T element : elements) {
            if (element.getId() == id) {
                return element;
            }
        }
        return null;
    }

    /** Supprime l'élément correspondant ; sans effet si l'id n'existe pas. */
    @Override
    public void supprimer(int id) {
        elements.removeIf(element -> element.getId() == id);
    }

    @Override
    public List<T> trouverTous() {
        return elements;
    }
}

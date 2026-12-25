package ecommerce;

import java.util.List;

/** Contrat générique des opérations de gestion d'une collection d'objets. */
public interface Repository<T> {
    void ajouter(T element);

    T rechercherParId(int id);

    void supprimer(int id);

    List<T> trouverTous();
}

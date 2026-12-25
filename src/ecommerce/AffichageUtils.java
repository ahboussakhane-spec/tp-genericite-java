package ecommerce;

import java.util.List;

/** Classe non générique contenant une méthode statique générique. */
public class AffichageUtils {

    public static <T> void afficherListe(List<T> liste) {
        for (T element : liste) {
            System.out.println(element);
        }
    }
}

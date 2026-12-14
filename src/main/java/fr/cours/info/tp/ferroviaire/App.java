package fr.cours.info.tp.ferroviaire;

import fr.cours.info.tp.ferroviaire.cartographie.models.Gare;

/**
 * Application Gestionnaire du reseau ferroviaire.
 *
 * <p>Realise le scenario d'utilisation n°1 du sujet : le gestionnaire de la
 * cartographie ajoute une nouvelle gare avec un quai.</p>
 *
 * <p>L'association des deux chemins de fer (un a une voie, l'autre a deux)
 * suivra des que la bibliotheque exposera les classes CheminDeFer et Voie.</p>
 */
public class App {

    public static void main(String[] args) {
        Gare gare = new Gare();
        gare.setNom("Le Mans");
        gare.setNombreQuais(1);

        System.out.printf("Gare creee : %s (%d quai)%n",
                gare.getNom(), gare.getNombreQuais());
    }
}

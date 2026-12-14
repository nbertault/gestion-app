package fr.cours.info.tp.ferroviaire.services;

import org.openapitools.model.Train;
import org.springframework.stereotype.Service;

/**
 * Services de gestion du parc de trains.
 */
@Service
public class TrainService {

    /**
     * Cree un train vide a partir de son matricule.
     *
     * @param matricule matricule du train
     * @return le train cree, sans wagon
     */
    public Train creer(String matricule) {
        Train train = new Train();
        train.setMatricule(matricule);
        return train;
    }
}

package acvl.controllers;

import acvl.model.Hero;
import acvl.model.salles.*;

public class SalleController {

    public Salle createStartRoom() {
        return new SalleVide(true);
    }

    public Salle genererSalle(int nbSalle) {
        if (nbSalle == 10) {
            return new SalleTresor();
        }
        // Logique pour générer les salles aléatoires
        float random = (float) MainController.generator.nextDouble();
        if (random < 1. / 3.) {
            return new SalleVide();
        } else if (random < 2. / 3.) {
            return new SalleMonstre(nbSalle);
        } else {
            return new SalleCraft();
        }
    }
}

package acvl.model.salles;

import acvl.controllers.MainController;
import acvl.model.Coffre;
import acvl.model.Monstre;
import acvl.model.equipement.Equipement;

import java.util.ArrayList;
import java.util.List;

public abstract class Salle {
    protected Coffre coffre;


    protected Salle( ) {
        if (MainController.generator.nextDouble() > 0.5) {
            this.coffre = new Coffre("1 + 1 ? ", "2");
        }
    }

    protected Salle(boolean noChest) {
        if (!noChest) {
            if (MainController.generator.nextDouble() > 0.5) {
                this.coffre = new Coffre("1 + 1 ? ", "2");
            }
        }
    }


    public boolean hasMonstre(){
        return false;
    }

    public boolean hasCoffre(){
        return coffre != null && !coffre.isOpened();
    }

    public boolean hasCraft(){
        return false;
    }

    public boolean isExit() {
        return false;
    }

    public Monstre getMonstre() {
        return null;
    }

    public abstract String getDetails();

    public Coffre getCoffre() {
        return coffre;
    }
}

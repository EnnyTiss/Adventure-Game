package acvl.controllers;

import acvl.model.Coffre;
import acvl.model.Hero;
import acvl.model.equipement.ArmeBase;
import acvl.model.equipement.Equipement;

public class CoffreController {

    public static Equipement ouvrirCoffre(Coffre coffre, String reponse) {
        coffre.setOpened(true);
        if(reponse.equalsIgnoreCase(coffre.getReponse())){
            return new ArmeBase(20, 10, "Epée en bois");
        }
        return null;
    }

    public static Equipement ouvrirCoffreFinal(Coffre coffre, String reponse, Hero hero) {
        if(reponse.equalsIgnoreCase(coffre.getReponse())){
            coffre.setOpened(true);
            return new ArmeBase(20, 10, "Epée en bois");
        } else {
            hero.retirerPV();
            return null;
        }
    }
}

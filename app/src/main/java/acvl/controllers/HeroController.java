package acvl.controllers;

import acvl.model.Hero;
import acvl.model.Monstre;
import acvl.model.equipement.Equipement;

import java.util.List;

public class HeroController {
    private static Hero hero;

    public HeroController() {
        hero = new Hero(100, 100, 0, 0);
    }

    public static Hero getHero() {
        return hero;
    }

    public static boolean ranger(Equipement equipement) {
        List<Equipement> currentInventaire = hero.getInventaire();
        if (currentInventaire.size() == 3) {
            return false;
        }
        hero.ajouterInventaire(equipement);
        return true;
    }

    public static boolean equiper(Equipement equipement) {
        List<Equipement> currentEquipement = hero.getEquipement();
        if (currentEquipement.size() < 1) {
            hero.ajouterEquipement(equipement);
            return true;
        }
        Equipement currentEquipementElement = currentEquipement.get(0);
        ranger(currentEquipementElement);
        hero.retirerEquipement(currentEquipementElement);
        hero.ajouterEquipement(equipement);
        return false;
    }

    public static boolean equiper(Equipement equipement, boolean force) {
        if (!force) {
            return equiper(equipement);
        } else {
            List<Equipement> currentEquipement = hero.getEquipement();
            if (currentEquipement.size() >= 1) {
                Equipement currentEquipementElement = currentEquipement.get(0);
                ranger(currentEquipementElement);
                hero.retirerEquipement(currentEquipementElement);
            }
            hero.ajouterEquipement(equipement);
            return true;
        }
    }

    public void retirerInventaire(Equipement equipement) {
        hero.retirerInventaire(equipement);
    }

    public void retirerEquipement(Equipement equipement) {
        hero.retirerEquipement(equipement);
    }

    public boolean combattre() {
        Monstre monstre = hero.getSalleCourante().getMonstre();
        int pvLeftHero = hero.getPointsVie();
        int pvLeftMonstre = monstre.getPointDeVie();

        while (pvLeftHero > 0 && pvLeftMonstre > 0) {
            pvLeftMonstre -= hero.getPointsForce();
            pvLeftHero -= monstre.getPointDeForce();
        }
        if (pvLeftHero <= 0 && pvLeftMonstre <= 0) {
            // C'est Gagné
            return true;
        } else if (pvLeftHero <= 0) {
            // C'est Perdu
            return false;
        } else {
            // C'est Gagné
            return true;
        }
    }
}

package acvl.controllers;

import java.util.List;
import java.util.Random;

import acvl.model.Coffre;
import acvl.model.Hero;
import acvl.model.equipement.Arme;
import acvl.model.equipement.ArmeComposee;
import acvl.model.equipement.Equipement;
import acvl.model.salles.Salle;
import acvl.model.salles.SalleCraft;

public class MainController {
    private static HeroController heroController = new HeroController();
    private static SalleController salleController = new SalleController();
    private static CraftController craftController = new CraftController();

    private static int nbSalle = 1;

    private static final long seed = System.currentTimeMillis();
    public static Random generator = new Random(seed);

    public static void instanciate() {
        Salle salle = salleController.createStartRoom();
        Hero hero = heroController.getHero();
        hero.setSalleCourante(salle);
    }

    public static void changerSalle() {
        nbSalle++;
        Salle salle = salleController.genererSalle(nbSalle);
        Hero hero = heroController.getHero();
        hero.setSalleCourante(salle);
    }

    public static Equipement ouvrirCoffre(Coffre coffre, String reponse) {
        return CoffreController.ouvrirCoffre(coffre, reponse);
    }

    public static Equipement ouvrirCoffreFinal(Coffre coffre, String reponse, Hero hero) {
        return CoffreController.ouvrirCoffreFinal(coffre, reponse, hero);
    }

    public static boolean equiper(Equipement equipement) {
        return heroController.equiper(equipement);
    }

    public static boolean ranger(Equipement equipement) {
        return heroController.ranger(equipement);
    }

    public static Hero getHero() {
        return heroController.getHero();
    }

    public static boolean combattre() {
        return heroController.combattre();
    }

    public static ArmeComposee craft(Arme arme1, Arme arme2) {
        ArmeComposee nouvelEquipement = craftController.craftArme(arme1, arme2);
        List<Equipement> equipements = heroController.getHero().getEquipement();
        if (equipements.contains(arme1)) {
            heroController.retirerEquipement(arme1);
            heroController.retirerInventaire(arme2);
        } else if (equipements.contains(arme2)) {
            heroController.retirerEquipement(arme2);
            heroController.retirerInventaire(arme1);
        } else {
            heroController.retirerInventaire(arme1);
            heroController.retirerInventaire(arme2);
        }
        heroController.equiper(nouvelEquipement, true);
        ((SalleCraft) heroController.getHero().getSalleCourante()).craft();
        return nouvelEquipement;
    }
}

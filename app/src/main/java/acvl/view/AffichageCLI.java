package acvl.view;

import acvl.controllers.MainController;
import acvl.model.Coffre;
import acvl.model.Hero;
import acvl.model.equipement.Arme;
import acvl.model.equipement.ArmeBase;
import acvl.model.equipement.ArmeComposee;
import acvl.model.equipement.Equipement;
import acvl.model.salles.Salle;
import acvl.model.salles.SalleCraft;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AffichageCLI {

    private static MainController mainController = new MainController();;

    public static void afficherMenu() {
        int choix = askChoices(new String[] {
                TerminalColors.colorize("Lancer une partie", TerminalColors.GREEN),
                TerminalColors.colorize("Quitter", TerminalColors.RED)
        });

        switch (choix) {
            case 1:
                System.out.println("Lancement de la partie...");
                mainController.instanciate();
                System.out.flush();
                afficherSalle(mainController.getHero());
                break;
            case 2:
                System.out.println("Fermeture de l'application...");
                System.exit(0);
                break;
            default:
                System.out.println("Choix invalide");
        }
    }

    public static void afficherSalle(Hero hero) {
        System.out.flush();
        afficherHero(hero);
        Salle salle = hero.getSalleCourante();

        System.out.println(hero.getSalleCourante().getDetails());

        if (salle.hasMonstre()) {
            boolean survive = false;
            System.out.println("Un \033[0;31mmonstre\033[0m vous attaque !");
            int choixCharisme = askChoices(new String[] { "Attaquer", "Faire peur" });
            switch (choixCharisme) {
                case 1:
                    survive = mainController.combattre();
                    break;
                case 2:
                    System.out.println(
                            "Vous ne faites pas peur au monstre, il vous attaque ! (charisme not yet implemented)");
                    survive = mainController.combattre();
                    break;
                default:
                    System.out.println("Choix invalide");
            }
            if (!survive) {
                System.out.println(TerminalColors.colorize("Défaite, Vous êtes mort !", TerminalColors.RED)
                        + " Appuyez sur entrée pour quitter.");
                Scanner scanner = new Scanner(System.in);
                scanner.nextLine();
                System.exit(0);
            } else {
                System.out.println(
                        TerminalColors.colorize("Bien joué ! ", TerminalColors.GREEN) + "Vous avez fumé le monstre !");
            }

        }
        while (salle.hasCoffre() || salle.hasCraft()) {
            if (salle.isExit()) {
                // Quitter la salle
                break;
            }
            int choix = askChoices(salle.hasCoffre() && salle.hasCraft()
                    ? new String[] { "Ouvrir le coffre", "Fabriquer un équipement", "Quitter la salle" }
                    : salle.hasCoffre() ? new String[] { "Ouvrir le coffre", "Quitter la salle" }
                            : salle.hasCraft() ? new String[] { "Fabriquer un équipement", "Quitter la salle" }
                                    : new String[] {});

            if (choix == 1) {
                if (salle.hasCoffre()) {
                    afficherCoffre(salle.getCoffre());
                } else if (salle.hasCraft()) {
                    boolean craft = afficherCraft(salle);
                    if (!craft) {
                        break;
                    }
                } else {
                    // Quitter la salle
                    break;
                }
            } else if (choix == 2) {
                if (salle.hasCoffre() & salle.hasCraft()) {
                    boolean craft = afficherCraft(salle);
                    if (!craft) {
                        break;
                    }
                } else {
                    // Quitter la salle
                    break;
                }
            } else {
                // Quitter la salle
                break;
            }
        }

        System.out.flush();

        if (salle.isExit()) {
            System.out.println("Vous avez trouvé le coffre au trésor !");
            afficherCoffreFinal(salle.getCoffre());
            System.out.println("Félicitations, vous avez terminé le jeu, appuyez sur entrée pour quitter.");
            Scanner scanner = new Scanner(System.in);
            scanner.nextLine();
            System.exit(0);
        }

        int nbPortes = (int) (MainController.generator.nextDouble() * 3) + 1;
        String[] choixPortes = new String[nbPortes];
        for (int i = 0; i < nbPortes; i++) {
            choixPortes[i] = "Porte " + (i + 1);
        }

        System.out.println(nbPortes + " portes s'offrent à vous : ");

        askChoices(choixPortes);

        MainController.changerSalle();
        afficherSalle(hero);
    }

    private static void afficherCoffre(Coffre coffre) {
        System.out.println("Il y a une énigme écrite sur le coffre : ");
        System.out.println(coffre.getEnigme());
        Scanner sc = new Scanner(System.in);
        String tentative = sc.nextLine();

        Equipement butin = MainController.ouvrirCoffre(coffre, tentative);
        if (butin == null) {
            System.out.println("Mauvaise réponse, le coffre se scelle à jamais.");
        } else {
            System.out.println("Bonne réponse, le coffre s'est ouvert !");
            afficherEquipement(butin);
        }
    }

    private static void afficherCoffreFinal(Coffre coffre) {
        System.out.println("Il y a une énigme écrite sur le coffre : ");
        System.out.println(coffre.getEnigme());
        Scanner sc = new Scanner(System.in);
        String tentative = sc.nextLine();

        Equipement butin = null;

        Hero hero = MainController.getHero();

        while (!coffre.isOpened()) {
            butin = MainController.ouvrirCoffreFinal(coffre, tentative, hero);
            if (hero.getPointsVie() <= 0) {
                System.out.println("Vous etes mort !");
                System.out.println("Vous avez perdu");
                System.exit(0);
            }
            if (butin == null) {
                System.out.println("Mauvaise réponse, vous perdez des PV. PV restant : " + hero.getPointsVie());
                System.out.println("Nouvelle tentative");
                System.out.println(coffre.getEnigme());
                sc = new Scanner(System.in);
                tentative = sc.nextLine();
            } else {
                System.out.println("Bonne réponse, le coffre s'est ouvert !");
            }
        }
    }

    private static boolean afficherCraft(Salle salle) {
        Arme[] choixArmes = askChoicesWeapons();
        if (choixArmes == null) {
            System.out.println("Vous n'avez pas assez d'armes pour fabriquer un équipement.");
            ((SalleCraft) salle).craft();
            return false;
        }
        ArmeComposee nouvelleArme = mainController.craft(choixArmes[0], choixArmes[1]);
        System.out.println("Vous avez fabriqué un équipement : "
                + TerminalColors.colorize(nouvelleArme.toString(), TerminalColors.PURPLE));
        return true;
    }

    private static void afficherEquipement(Equipement equipement) {
        System.out.flush();
        System.out
                .println("Vous avez trouvé un(e) " + TerminalColors.colorize(equipement.getNom(), TerminalColors.CYAN));
        System.out.println("Points d'attaque : " + equipement.getPointsForce());
        System.out.println("Points de défense : " + equipement.getPointsVie());

        switch (askChoices(new String[] { "Équiper", "Ranger dans l'inventaire", "Laisser" })) {
            case 1:
                boolean equipped = MainController.equiper(equipement);
                if (equipped) {
                    System.out.println("Vous avez équipé " + equipement.getNom());
                } else {
                    System.out.println(
                            "Vous aviez déjà un équipement équipé, ce dernier a été rangé dans l'inventaire, ou jeté si votre inventaire est plein.");
                }
                break;
            case 2:
                boolean stocked = MainController.ranger(equipement);
                if (stocked) {
                    System.out.println(
                            "Vous avez rangé " + TerminalColors.colorize(equipement.getNom(), TerminalColors.CYAN)
                                    + " dans l'inventaire.");
                } else {
                    System.out.println("Votre inventaire est plein, vous ne pouvez pas ranger cet équipement.");
                }
                break;
            case 3:
                break;
        }

    }

    private static int askChoices(String[] choices) {
        Scanner scanner = new Scanner(System.in);
        int choix = -1;
        boolean valid = false;

        while (!valid) {
            for (int i = 0; i < choices.length; i++) {
                System.out.println((i + 1) + ". " + choices[i]);
            }
            System.out.print("Choix : ");
            if (scanner.hasNextInt()) {
                choix = scanner.nextInt();
                if (choix > 0 && choix <= choices.length) {
                    valid = true;
                } else {
                    if (choix == 0) {
                        System.exit(0);
                    }
                    System.out.println(TerminalColors.colorize("Veuillez entrer un choix valide.", TerminalColors.RED));
                }
            } else {
                System.out.println(TerminalColors.colorize("Veuillez entrer un entier valide.", TerminalColors.RED));
                scanner.next();
            }
        }
        return choix;
    }

    private static Arme[] askChoicesWeapons() {
        Scanner scanner = new Scanner(System.in);
        int choix1 = -1;
        int choix2 = -1;
        Equipement equipement1 = null;
        Equipement equipement2 = null;
        boolean valid1 = false;
        boolean valid2 = false;

        List<Equipement> equipements = MainController.getHero().getEquipement();
        List<Equipement> equipementsInventary = MainController.getHero().getInventaire();
        equipements.addAll(equipementsInventary);

        if (equipements.size() < 2) {
            return null;
        }

        while (!(valid1 && valid2)) {
            System.out.println("Choisissez deux armes à fusionner : ");
            for (int i = 0; i < equipements.size(); i++) {
                System.out.println((i + 1) + ". " + equipements.get(i));
            }
            if (!valid1) {
                System.out.print("Choix 1 : ");
                if (scanner.hasNextInt()) {
                    choix1 = scanner.nextInt();
                    if (choix1 > 0 && choix1 <= equipements.size()) {
                        valid1 = true;
                        equipement1 = equipements.get(choix1 - 1);
                        equipements.remove(choix1 - 1);
                    } else {
                        if (choix1 == 0) {
                            System.exit(0);
                        }
                        System.out.println(
                                TerminalColors.colorize("Veuillez entrer un choix valide.", TerminalColors.RED));
                    }
                } else {
                    System.out
                            .println(TerminalColors.colorize("Veuillez entrer un entier valide.", TerminalColors.RED));
                    scanner.next();
                }
            } else {
                System.out.println("Arme 1 choisie : " + equipement1);
                System.out.print("Choix 2 : ");
                if (scanner.hasNextInt()) {
                    choix2 = scanner.nextInt();
                    if (choix2 > 0 && choix2 <= equipements.size()) {
                        valid2 = true;
                        equipement2 = equipements.get(choix2 - 1);
                    } else {
                        if (choix2 == 0) {
                            System.exit(0);
                        }
                        System.out.println(
                                TerminalColors.colorize("Veuillez entrer un choix valide.", TerminalColors.RED));
                    }
                } else {
                    System.out
                            .println(TerminalColors.colorize("Veuillez entrer un entier valide.", TerminalColors.RED));
                    scanner.next();
                }
            }
        }

        Arme[] choosedWeapons = new Arme[2];
        choosedWeapons[0] = (Arme) equipement1;
        choosedWeapons[1] = (Arme) equipement2;
        return choosedWeapons;
    }

    private static void afficherHero(Hero hero) {
        // Specs du héro
        System.out.println(TerminalColors.colorize("Points de vie : ", TerminalColors.YELLOW) + hero.getPointsVie());
        System.out
                .println(TerminalColors.colorize("Points de force : ", TerminalColors.YELLOW) + hero.getPointsForce());

        // Pas encore implémenté
        // System.out.println("Points d'intelligence : " +
        // hero.getPointsIntelligence());
        // System.out.println("Points de charisme : " + hero.getPointsCharisme());

        // Équipement et inventaire
        System.out.println(TerminalColors.colorize("Inventaire : ", TerminalColors.YELLOW));
        for (Equipement equipement : hero.getInventaire()) {
            System.out.println(TerminalColors.colorize(equipement.getNom(),
                    equipement.isArmeComposee() ? TerminalColors.PURPLE : TerminalColors.BLUE));
        }

        System.out.println(TerminalColors.colorize("Équipement : ", TerminalColors.YELLOW));
        for (Equipement equipement : hero.getEquipement()) {
            System.out.println(TerminalColors.colorize(equipement.getNom(),
                    equipement.isArmeComposee() ? TerminalColors.PURPLE : TerminalColors.BLUE));
        }
    }
}

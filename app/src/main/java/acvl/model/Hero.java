package acvl.model;

import acvl.model.equipement.Equipement;
import acvl.model.salles.Salle;
import com.google.common.cache.AbstractCache;

import java.util.ArrayList;
import java.util.List;

public class Hero {
    private int pointsVie;
    private int pointsForce;
    private int pointsIntelligence;
    private int pointsCharisme;
    private Salle salleCourante;
    private List<Equipement> inventaire;

    private List<Equipement> equipement;

    public Hero(int pointsVie, int pointsForce, int pointsIntelligence, int pointsCharisme) {
        this.pointsVie = pointsVie;
        this.pointsForce = pointsForce;
        this.pointsIntelligence = pointsIntelligence;
        this.pointsCharisme = pointsCharisme;
        this.inventaire = new ArrayList<>();
        this.equipement = new ArrayList<>();
    }

    public void setSalleCourante(Salle salle) {
        this.salleCourante = salle;
    }

    public Salle getSalleCourante() {
        return salleCourante;
    }

    public void ajouterEquipement(Equipement equipement) {
        if (this.equipement.size() < 1) {
            this.equipement.add(equipement);
            this.pointsForce += equipement.getPointsForce();
            this.pointsVie += equipement.getPointsVie();
        }
    }

    public void retirerEquipement(Equipement equipement) {
        this.equipement.remove(equipement);
        this.pointsForce -= equipement.getPointsForce();
        this.pointsVie -= equipement.getPointsVie();
    }

    public void ajouterInventaire(Equipement equipement) {
        if (inventaire.size() < 3) {
            inventaire.add(equipement);
        } else {
            System.out.println("Inventaire plein !");
        }
    }

    public void retirerInventaire(Equipement equipement) {
        inventaire.remove(equipement);
    }

    public void fusionnerArmes() {
        // Logique pour fusionner les armes dans l'inventaire
    }

    public void retirerPV() {
        this.pointsVie -= 10;
    }

    public int getPointsVie() {
        return pointsVie;
    }

    public int getPointsForce() {
        return pointsForce;
    }

    public int getPointsIntelligence() {
        return pointsIntelligence;
    }

    public int getPointsCharisme() {
        return pointsCharisme;
    }

    public List<Equipement> getInventaire() {
        return inventaire;
    }

    public List<Equipement> getEquipement() {
        return equipement;
    }
}

package acvl.model.equipement;

public abstract class Equipement {
    protected int pointsVie;
    protected int pointsForce;

    protected String nom;

    public Equipement(int pointsVie, int pointsForce, String nom) {
        this.pointsVie = pointsVie;
        this.pointsForce = pointsForce;
        this.nom = nom;
    }

    public int getPointsVie() {
        return pointsVie;
    }

    public int getPointsForce() {
        return pointsForce;
    }

    public String getNom() {
        return nom;
    }

    public String toString() {
        return "Equipement : " + this.nom + " (PV : " + this.pointsVie + ", PF : " + this.pointsForce + ")";
    }

    public boolean isArmeBase() {
        return false;
    }

    public boolean isArmeComposee() {
        return false;
    }

    public boolean isArme() {
        return false;
    }
}


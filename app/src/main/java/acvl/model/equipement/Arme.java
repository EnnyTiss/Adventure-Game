package acvl.model.equipement;

public abstract class Arme extends Equipement{
    public Arme(int pointsVie, int pointsForce, String nom) {
        super(pointsVie, pointsForce, nom);
    }

    public String toString() {
        return "Arme : " + this.nom + " (PV : " + this.pointsVie + ", PF : " + this.pointsForce + ")";
    }

    public boolean equals(Object o) {
        if (o instanceof Arme) {
            Arme arme = (Arme) o;
            return this.pointsVie == arme.pointsVie && this.pointsForce == arme.pointsForce && this.nom.equals(arme.nom);
        }
        return false;
    }

    @Override
    public boolean isArme() {
        return true;
    }
}

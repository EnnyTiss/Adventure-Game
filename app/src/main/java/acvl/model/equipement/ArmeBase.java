package acvl.model.equipement;

public class ArmeBase extends Arme {

    public ArmeBase(int pointsVie, int pointsForce, String nom) {
        super(pointsVie, pointsForce, nom);
    }

    @Override
    public boolean isArmeBase() {
        return true;
    }
}

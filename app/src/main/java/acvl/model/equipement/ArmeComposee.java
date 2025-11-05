package acvl.model.equipement;

import java.util.List;

public class ArmeComposee extends Arme {
    private List<Arme> armesFusionnees;

    public ArmeComposee(List<Arme> armesFusionnees) {
        super(0, 0, armesFusionnees.get(0).getNom() + "+"); // Ces valeurs peuvent être calculées à partir des armes fusionnées
        this.armesFusionnees = armesFusionnees;
        calculerPoints();
    }

    private void calculerPoints() {
        for (Arme arme : armesFusionnees) {
            this.pointsVie += arme.pointsVie;
            this.pointsForce += arme.pointsForce;
        }
    }

    public String toString() {
        return "Arme Composée : " + this.nom + " (PV : " + this.pointsVie + ", PF : " + this.pointsForce + ")";
    }

    @Override
    public boolean isArmeComposee() {
        return true;
    }
}

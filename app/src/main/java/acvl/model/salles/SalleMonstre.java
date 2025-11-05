package acvl.model.salles;

import acvl.model.Monstre;

public class SalleMonstre extends Salle {
    private Monstre monstre;

    public SalleMonstre(int nbSalle) {
        super();
        this.monstre = new Monstre(10 * nbSalle, 10 * nbSalle, 10 * nbSalle);
    }

    @Override
    public Monstre getMonstre() {
        return monstre;
    }

    @Override
    public boolean hasMonstre() {
        return true;
    }

    @Override
    public String getDetails() {
        return "Vous êtes dans une salle avec un monstre.";
    }

}

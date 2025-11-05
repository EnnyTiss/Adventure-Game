package acvl.model.salles;

import acvl.model.Coffre;
import acvl.model.Monstre;

public class SalleTresor extends Salle {
    private Monstre boss;

    public SalleTresor() {
        super();
        this.boss = new Monstre(400, 50, 500);
        this.coffre = new Coffre("1 + 1 ?", "2");
        // this.boss = new Monstre(5, 5, 5);
    }

    @Override
    public Monstre getMonstre() {
        return boss;
    }

    @Override
    public String getDetails() {
        return "Vous êtes arrivé à la salle du trésor ! Un monstre garde le trésor, vous devez le vaincre pour obtenir le trésor.";
    }

    @Override
    public boolean hasMonstre() {
        return true;
    }

    @Override
    public boolean isExit() {
        return true;
    }
}

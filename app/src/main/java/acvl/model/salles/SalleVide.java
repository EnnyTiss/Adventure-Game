package acvl.model.salles;

public class SalleVide extends Salle{
    public SalleVide() {
        super();
    }

    public SalleVide(boolean start) {
        super(start);
    }

    @Override
    public String getDetails() {
        return "Vous êtes dans une salle sans spécificité.";
    }
}

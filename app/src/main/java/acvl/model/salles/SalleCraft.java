package acvl.model.salles;

public class SalleCraft extends Salle{
    public boolean craftUsed;
    public SalleCraft() {
        super();
        this.craftUsed = false;
    }

    @Override
    public boolean hasCraft() {
        return !craftUsed;
    }

    @Override
    public String getDetails() {
        return "Vous êtes dans une salle de craft.";
    }

    public void craft() {
        this.craftUsed = true;
    }
}

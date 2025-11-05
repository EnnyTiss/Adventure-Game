package acvl.model;

public class Monstre {
    private int pointsVie;
    private int pointsForce;
    private int pointsCharisme;

    public Monstre(int pointsVie, int pointsForce, int pointsCharisme) {
        this.pointsVie = pointsVie;
        this.pointsForce = pointsForce;
        this.pointsCharisme = pointsCharisme;
    }

    public int getPointDeVie() {
        return pointsVie;
    }

    public int getPointDeForce() {
        return pointsForce;
    }

    public int getPointDeCharisme() {
        return pointsCharisme;
    }
}

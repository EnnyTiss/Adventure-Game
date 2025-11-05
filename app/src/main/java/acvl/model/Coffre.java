package acvl.model;

import java.util.Scanner;

public class Coffre {
    private String question;
    private String reponse;
    private boolean opened;

    public Coffre(String question, String reponse) {
        this.question = question;
        this.reponse = reponse;
        this.opened = false;
    }

    public String getEnigme() {
        return question;
    }

    public String getReponse() {
        return reponse;
    }

    public boolean isOpened(){
        return this.opened;
    }

    public void setOpened(boolean opened) {
        this.opened = opened;
    }
}


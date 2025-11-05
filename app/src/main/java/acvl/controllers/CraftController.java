package acvl.controllers;

import acvl.model.equipement.Arme;
import acvl.model.equipement.ArmeComposee;
import acvl.model.equipement.Equipement;

import java.util.ArrayList;
import java.util.List;

public class CraftController {

    public ArmeComposee craftArme(Arme equipement, Arme autreEquipement) {
        List<Arme> armesFusionnees = new ArrayList<>();
        armesFusionnees.add(equipement);
        armesFusionnees.add(autreEquipement);
        return new ArmeComposee(armesFusionnees);
    }
}

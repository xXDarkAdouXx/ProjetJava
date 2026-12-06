package vehicules;

import interfaces.Maintenable;

public class Moto extends Vehicule implements Maintenable {
    private int cylindree;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    public Moto() {
        this("N/A", "N/A", "N/A", 0.0, 0);
        System.out.println("Constructeur par défaut Moto appelé");
    }

    public Moto(String immatriculation, String marque, String modele, double tarifJournalier, int cylindree) {
        super(immatriculation, marque, modele, tarifJournalier);
        this.cylindree = cylindree;
        System.out.println("Constructeur d'initialisation Moto appelé");
    }

    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }


    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    @Override
    public boolean necessiteEntretien() {
        return getKilometrage() >= kmProchainEntretien;
    }

    @Override
    public void effectuerEntretien() {
        setEtat(EtatVehicule.EN_MAINTENANCE);
        journaliser("entretien effectué à " + getKilometrage() + " km");
        kmProchainEntretien = getKilometrage() + KM_ENTRE_ENTRETIENS;
        setEtat(EtatVehicule.DISPONIBLE);
    }


    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours;
    }

    @Override
    public String getCategorie() {
        return "Moto";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" - %d cm3", cylindree);
    }
}
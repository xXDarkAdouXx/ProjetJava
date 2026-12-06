package vehicules;

import interfaces.Maintenable;

public class Utilitaire extends Vehicule implements Maintenable {
    private double volumeChargement;
    private double capaciteCharge;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    public Utilitaire() {
        this("N/A", "N/A", "N/A", 0.0, 0.0, 0.0);
        System.out.println("Constructeur par défaut Utilitaire appelé");
    }

    public Utilitaire(String immatriculation, String marque, String modele, double tarifJournalier,
                      double volumeChargement, double capaciteCharge) {
        super(immatriculation, marque, modele, tarifJournalier);
        this.volumeChargement = volumeChargement;
        this.capaciteCharge = capaciteCharge;
        System.out.println("Constructeur d'initialisation Utilitaire appelé");
    }

    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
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
        return tarifJournalier * nbJours + 20;
    }

    @Override
    public String getCategorie() {
        return "Utilitaire";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" - %.1f m3 - %.0f kg", volumeChargement, capaciteCharge);
    }
}
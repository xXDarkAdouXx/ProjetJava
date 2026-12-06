package vehicules;

import interfaces.Maintenable;

/** Moto de location. Le tarif ne comporte pas de remise. */
public class Moto extends Vehicule implements Maintenable {
    private int cylindree;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    /** Crée une moto par défaut. */
    public Moto() {
        this("N/A", "N/A", "N/A", 0.0, 0);
        System.out.println("Constructeur par défaut Moto appelé");
    }

    /**
     * Crée une moto.
     *
     * @param immatriculation immatriculation unique
     * @param marque          marque
     * @param modele          modèle
     * @param tarifJournalier tarif par jour en euros
     * @param cylindree       cylindrée en cm3
     */
    public Moto(String immatriculation, String marque, String modele, double tarifJournalier, int cylindree) {
        super(immatriculation, marque, modele, tarifJournalier);
        this.cylindree = cylindree;
        System.out.println("Constructeur d'initialisation Moto appelé");
    }

    /**
     * Indique si la moto nécessite un permis A2 ou A.
     *
     * @return true si la cylindrée dépasse 125 cm3
     */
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


    /**
     * Tarif = tarif journalier x nbJours, sans remise.
     *
     * @param nbJours durée de la location en jours
     * @return le tarif en euros
     */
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
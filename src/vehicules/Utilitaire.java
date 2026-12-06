package vehicules;

import interfaces.Maintenable;

/**
 * Véhicule utilitaire destiné au transport de marchandises.
 * Le tarif comporte 20 euros de frais fixes.
 */
public class Utilitaire extends Vehicule implements Maintenable {
    private double volumeChargement;
    private double capaciteCharge;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    /** Crée un utilitaire par défaut. */
    public Utilitaire() {
        this("N/A", "N/A", "N/A", 0.0, 0.0, 0.0);
        System.out.println("Constructeur par défaut Utilitaire appelé");
    }

    /**
     * Crée un utilitaire.
     *
     * @param immatriculation  immatriculation unique
     * @param marque           marque
     * @param modele           modèle
     * @param tarifJournalier  tarif par jour en euros
     * @param volumeChargement volume utile en m3
     * @param capaciteCharge   charge maximale en kg
     */
    public Utilitaire(String immatriculation, String marque, String modele, double tarifJournalier,
                      double volumeChargement, double capaciteCharge) {
        super(immatriculation, marque, modele, tarifJournalier);
        this.volumeChargement = volumeChargement;
        this.capaciteCharge = capaciteCharge;
        System.out.println("Constructeur d'initialisation Utilitaire appelé");
    }

    /**
     * Indique si l'utilitaire peut transporter un poids donné.
     *
     * @param poidsKg poids à transporter en kg
     * @return true si le poids ne dépasse pas la capacité de charge
     */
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



    /**
     * Tarif = tarif journalier x nbJours + 20 euros de frais fixes.
     *
     * @param nbJours durée de la location en jours
     * @return le tarif en euros
     */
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
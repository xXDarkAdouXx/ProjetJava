package vehicules;

import java.util.Arrays;

/** Voiture haut de gamme, avec chauffeur et options premium éventuels. */
public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private String[] options;

    /** Crée un véhicule de luxe par défaut. */
    public VehiculeLuxe() {
        this("N/A", "N/A", "N/A", 0.0, 0, "N/A", false, false, new String[0]);
        System.out.println("Constructeur par défaut VehiculeLuxe appelé");
    }

    /**
     * Crée un véhicule de luxe.
     *
     * @param immatriculation  immatriculation unique
     * @param marque           marque
     * @param modele           modèle
     * @param tarifJournalier  tarif par jour en euros
     * @param nombrePlaces     nombre de places
     * @param typeCarburant    type de carburant
     * @param boiteAutomatique true si boîte automatique
     * @param chauffeurInclus  true si un chauffeur est fourni
     * @param options          liste des options premium
     */
    public VehiculeLuxe(String immatriculation, String marque, String modele, double tarifJournalier,
                        int nombrePlaces, String typeCarburant, boolean boiteAutomatique,
                        boolean chauffeurInclus, String[] options) {
        super(immatriculation, marque, modele, tarifJournalier,
                nombrePlaces, typeCarburant, boiteAutomatique);
        this.chauffeurInclus = chauffeurInclus;
        this.options = options;
        System.out.println("Constructeur d'initialisation VehiculeLuxe appelé");
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" - %s - options : %s",
                chauffeurInclus ? "avec chauffeur" : "sans chauffeur",
                Arrays.toString(options));
    }

    /**
     * Tarif = tarif Voiture (remise de 10 % incluse) x 1.5,
     * plus 80 euros par jour si le chauffeur est inclus.
     *
     * @param nbJours durée de la location en jours
     * @return le tarif en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        double montant = super.calculerTarifLocation(nbJours) * 1.5;
        if (chauffeurInclus) {
            montant += 80 * nbJours;
        }
        return montant;
    }

    @Override
    public String getCategorie() {
        return "VehiculeLuxe";
    }


}
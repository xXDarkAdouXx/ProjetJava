package vehicules;

import java.util.Arrays;

public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private String[] options;

    public VehiculeLuxe() {
        this("N/A", "N/A", "N/A", 0.0, 0, "N/A", false, false, new String[0]);
        System.out.println("Constructeur par défaut VehiculeLuxe appelé");
    }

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
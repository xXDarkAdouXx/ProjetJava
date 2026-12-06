package vehicules;
import interfaces.Maintenable;

public class Voiture extends Vehicule implements Maintenable {
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    public Voiture() {
        this("N/A", "N/A", "N/A", 0.0, 0, "N/A", false);
        System.out.println("Constructeur par défaut Voiture appelé");
    }

    public Voiture(String immatriculation, String marque, String modele, double tarifJournalier, int nombrePlaces, String typeCarburant, boolean boiteAutomatique){
        super(immatriculation, marque, modele, tarifJournalier);
        this.nombrePlaces = nombrePlaces;
        this.typeCarburant = typeCarburant;
        this.boiteAutomatique = boiteAutomatique;
        System.out.println("Constructeur d'initialisation Voiture appelé");
    }

    public Voiture(Voiture v) {
        super(v);
        this.nombrePlaces = v.nombrePlaces;
        this.typeCarburant = v.typeCarburant;
        this.boiteAutomatique = v.boiteAutomatique;
        this.kmProchainEntretien = v.kmProchainEntretien;
        System.out.println("Constructeur de copie Voiture appelé");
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
    public String toString() {
        return super.toString() + String.format(" - %d places - %s - %s",
                nombrePlaces, typeCarburant,
                boiteAutomatique ? "automatique" : "manuelle");
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        if(nbJours >= 7){
            return (tarifJournalier * nbJours) * 0.9;
        }
        return tarifJournalier * nbJours;
    }

    @Override
    public String getCategorie() {
        return "Voiture";
    }
}



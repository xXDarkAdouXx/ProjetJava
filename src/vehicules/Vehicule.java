package vehicules;

import interfaces.Assurable;
import interfaces.Reservable;
import clients.Client;
import java.util.Objects;

public abstract class Vehicule implements Assurable, Reservable {
    protected String immatriculation;
    protected String marque;
    protected String modele;
    private int kilometrage;
    protected double tarifJournalier;
    protected EtatVehicule etat;
    private static int compteurVehicules = 0;
    public static final String DEVISE = "EUR";
    private double franchise;
    private boolean assure;


    public Vehicule(){
        this("N/A","N/A","N/A",0.0);
        System.out.println("Constructeur par défaut appelé");
    }

    public Vehicule(String immatriculation, String marque, String modele, double tarifJournalier){
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.tarifJournalier = tarifJournalier;
        this.kilometrage = 0;
        this.etat = EtatVehicule.DISPONIBLE;
        compteurVehicules++;
        System.out.println("Constructeur d'initialisation appelé");
    }

    protected Vehicule(Vehicule v){
        this.immatriculation = v.immatriculation;
        this.marque = v.marque;
        this.modele = v.modele;
        this.etat = v.etat;
        this.kilometrage = v.kilometrage;
        this.tarifJournalier = v.tarifJournalier;
        compteurVehicules++;
        System.out.println("Constructeur de copie appelé");
    }

    public void rouler(int km){
        this.kilometrage += km;
    }


    public void afficherInfos() {
        System.out.println("Vehicule{immatriculation='" + this.immatriculation + "', "
                + "marque='" + this.marque + "', "
                + "modele='" + this.modele + "', "
                + "km=" + this.kilometrage + ", "
                + "tarif=" + this.tarifJournalier + ", "
                + "etat=" + this.etat + "}");
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public double getTarifJournalier() {
        return tarifJournalier;
    }

    public boolean isDisponible() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }


    public void setKilometrage(int kilometrage) {
        if (kilometrage < 0) {
            System.out.println("Erreur : le kilométrage ne peut pas être négatif.");
        } else {
            this.kilometrage = kilometrage;
        }
    }

    public void setTarifJournalier(double tarifJournalier) {
        if (tarifJournalier < 0) {
            System.out.println("Erreur : le tarif journalier ne peut pas être négatif.");
        } else {
            this.tarifJournalier = tarifJournalier;
        }
    }

    public void setEtat(EtatVehicule etat){this.etat = etat;}


    public static int getCompteurVehicules(){
        return  compteurVehicules;
    }

    public abstract double calculerTarifLocation(int nbJours);

    public abstract String getCategorie();

    protected void journaliser(String action) {
        System.out.println("[LOG] " + getCategorie() + " " + immatriculation + " : " + action);
    }

    @Override
    public double calculerPrimeAssurance() {
        return TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    @Override
    public boolean estAssure() {
        return assure;
    }

    @Override
    public void souscrireAssurance(double montantFranchise) {
        this.franchise = montantFranchise;
        this.assure = true;
        journaliser("assurance souscrite (franchise " + montantFranchise + " " + DEVISE + ")");
    }

    @Override
    public boolean estDisponiblePourReservation() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    @Override
    public void reserver(Client client, int dureeJours) {
        this.etat = EtatVehicule.LOUE;
        journaliser("réservé par " + client.getNom() + " pour " + dureeJours + " jours");
    }

    @Override
    public void libererReservation() {
        this.etat = EtatVehicule.DISPONIBLE;
        journaliser("réservation libérée");
    }

    @Override
    public String toString() {
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE, etat);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicule autre = (Vehicule) obj;
        return this.immatriculation.equals(autre.immatriculation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.immatriculation);
    }
}
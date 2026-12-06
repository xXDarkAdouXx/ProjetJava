package vehicules;

import interfaces.Assurable;
import interfaces.Reservable;
import clients.Client;
import java.util.Objects;

/**
 * Classe abstraite représentant un véhicule de l'agence.
 * Chaque catégorie (voiture, moto, utilitaire...) définit son propre calcul de tarif.
 * Un véhicule est assurable et réservable ; son cycle de vie est décrit par {@link EtatVehicule}.
 */
public abstract class Vehicule implements Assurable, Reservable {
    /** Immatriculation unique du véhicule. */
    protected String immatriculation;
    /** Marque du véhicule. */
    protected String marque;
    /** Modèle du véhicule. */
    protected String modele;
    private int kilometrage;
    /** Tarif de location journalier en euros. */
    protected double tarifJournalier;
    /** État actuel du véhicule (disponible, loué, en maintenance). */
    protected EtatVehicule etat;
    private static int compteurVehicules = 0;
    /** Devise utilisée pour tous les montants. */
    public static final String DEVISE = "EUR";
    private double franchise;
    private boolean assure;


    /** Crée un véhicule par défaut (valeurs "N/A", tarif nul). */
    public Vehicule(){
        this("N/A","N/A","N/A",0.0);
        System.out.println("Constructeur par défaut appelé");
    }

    /**
     * Crée un véhicule neuf : 0 km, état DISPONIBLE.
     *
     * @param immatriculation immatriculation unique du véhicule
     * @param marque          marque du véhicule
     * @param modele          modèle du véhicule
     * @param tarifJournalier tarif de location par jour en euros
     */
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

    /**
     * Crée une copie d'un véhicule existant (utilisé par les classes filles).
     *
     * @param v le véhicule à copier
     */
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

    /**
     * Ajoute des kilomètres au compteur du véhicule.
     *
     * @param km nombre de kilomètres parcourus
     */
    public void rouler(int km){
        this.kilometrage += km;
    }


    /** Affiche l'état complet du véhicule sur la console. */
    public void afficherInfos() {
        System.out.println("Vehicule{immatriculation='" + this.immatriculation + "', "
                + "marque='" + this.marque + "', "
                + "modele='" + this.modele + "', "
                + "km=" + this.kilometrage + ", "
                + "tarif=" + this.tarifJournalier + ", "
                + "etat=" + this.etat + "}");
    }

    /**
     * Retourne l'immatriculation.
     *
     * @return l'immatriculation du véhicule
     */
    public String getImmatriculation() {
        return immatriculation;
    }

    /**
     * Retourne la marque.
     *
     * @return la marque du véhicule
     */
    public String getMarque() {
        return marque;
    }

    /**
     * Retourne le modèle.
     *
     * @return le modèle du véhicule
     */
    public String getModele() {
        return modele;
    }

    /**
     * Retourne le kilométrage.
     *
     * @return le kilométrage actuel
     */
    public int getKilometrage() {
        return kilometrage;
    }

    /**
     * Retourne le tarif journalier.
     *
     * @return le tarif journalier en euros
     */
    public double getTarifJournalier() {
        return tarifJournalier;
    }

    /**
     * Indique si le véhicule est disponible.
     *
     * @return true si l'état est DISPONIBLE
     */
    public boolean isDisponible() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    /**
     * Retourne l'état actuel du véhicule.
     *
     * @return l'état (DISPONIBLE, LOUE ou EN_MAINTENANCE)
     */
    public EtatVehicule getEtat() {
        return etat;
    }

    /**
     * Modifie la marque.
     *
     * @param marque nouvelle marque
     */
    public void setMarque(String marque) {
        this.marque = marque;
    }

    /**
     * Modifie le modèle.
     *
     * @param modele nouveau modèle
     */
    public void setModele(String modele) {
        this.modele = modele;
    }


    /**
     * Modifie le kilométrage ; une valeur négative est refusée.
     *
     * @param kilometrage nouveau kilométrage
     */
    public void setKilometrage(int kilometrage) {
        if (kilometrage < 0) {
            System.out.println("Erreur : le kilométrage ne peut pas être négatif.");
        } else {
            this.kilometrage = kilometrage;
        }
    }

    /**
     * Modifie le tarif journalier ; une valeur négative est refusée.
     *
     * @param tarifJournalier nouveau tarif en euros
     */
    public void setTarifJournalier(double tarifJournalier) {
        if (tarifJournalier < 0) {
            System.out.println("Erreur : le tarif journalier ne peut pas être négatif.");
        } else {
            this.tarifJournalier = tarifJournalier;
        }
    }

    /**
     * Modifie l'état du véhicule.
     *
     * @param etat nouvel état
     */
    public void setEtat(EtatVehicule etat){this.etat = etat;}


    /**
     * Retourne le nombre total de véhicules créés.
     *
     * @return le compteur de véhicules
     */
    public static int getCompteurVehicules(){
        return  compteurVehicules;
    }

    /**
     * Calcule le tarif d'une location selon la catégorie du véhicule.
     *
     * @param nbJours durée de la location en jours
     * @return le tarif en euros
     */
    public abstract double calculerTarifLocation(int nbJours);

    /**
     * Retourne le nom de la catégorie du véhicule.
     *
     * @return la catégorie (ex : "Voiture", "Moto")
     */
    public abstract String getCategorie();

    /**
     * Affiche un message de log : [LOG] catégorie immatriculation : action.
     *
     * @param action description de l'action effectuée
     */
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

    /**
     * Deux véhicules sont égaux s'ils ont la même immatriculation.
     *
     * @param obj l'objet à comparer
     * @return true si les immatriculations sont identiques
     */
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
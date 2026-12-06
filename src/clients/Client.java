package clients;

import vehicules.Vehicule;

import java.util.Objects;

/** Client de l'agence, identifié par son numéro de permis. */
public class Client {
    private String nom;
    private String prenom;
    private String numeroPermis;
    private String telephone;
    private int anneeNaissance;
    private static int compteurClients = 0;

    /** Crée un client par défaut (valeurs "N/A", né en 2000). */
    public Client() {
        this("N/A", "N/A", "N/A", "N/A", 2000);
        System.out.println("Constructeur par défaut appelé");
    }

    /**
     * Crée un client.
     *
     * @param nom            nom du client
     * @param prenom         prénom du client
     * @param numeroPermis   numéro de permis (identifiant unique)
     * @param telephone      numéro de téléphone
     * @param anneeNaissance année de naissance
     */
    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
        compteurClients++;
        System.out.println("Constructeur d'initialisation appelé");
    }

    /**
     * Crée une copie d'un client existant.
     *
     * @param c le client à copier
     */
    public Client(Client c) {
        this.nom = c.nom;
        this.prenom = c.prenom;
        this.numeroPermis = c.numeroPermis;
        this.telephone = c.telephone;
        this.anneeNaissance = c.anneeNaissance;
        compteurClients++;
        System.out.println("Constructeur de copie appelé");
    }

    /**
     * Calcule l'âge du client.
     *
     * @param anneeCourante l'année de référence
     * @return l'âge en années
     */
    public int calculerAge(int anneeCourante) {
        return anneeCourante - anneeNaissance;
    }

    /** Affiche les informations du client sur la console. */
    public void afficherInfos() {
        System.out.println("Client{nom='" + this.nom + "', prenom='" + this.prenom
                + "', permis='" + this.numeroPermis + "', tel='" + this.telephone
                + "', anneeNaissance=" + this.anneeNaissance + "}");
    }

    /**
     * Retourne le nom.
     *
     * @return le nom du client
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne le prénom.
     *
     * @return le prénom du client
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Retourne le téléphone.
     *
     * @return le numéro de téléphone
     */
    public String getTelephone() {
        return telephone;
    }

    /**
     * Retourne l'année de naissance.
     *
     * @return l'année de naissance
     */
    public int getAnneeNaissance() {
        return anneeNaissance;
    }

    /**
     * Retourne le numéro de permis.
     *
     * @return le numéro de permis (identifiant unique)
     */
    public String getNumeroPermis() {
        return numeroPermis;
    }

    /**
     * Modifie le nom.
     *
     * @param nom nouveau nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Modifie le prénom.
     *
     * @param prenom nouveau prénom
     */
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    /**
     * Modifie le téléphone.
     *
     * @param telephone nouveau numéro de téléphone
     */
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    /**
     * Retourne le nombre total de clients créés.
     *
     * @return le compteur de clients
     */
    public static int getCompteurClients() {
        return compteurClients;
    }

    /**
     * Retourne le taux de remise du client (aucune par défaut).
     *
     * @return le taux de remise (0.0 = aucune remise)
     */
    public double calculerRemise() {
        return 0.0;
    }

    @Override
    public String toString() {
        return String.format("%s %s - permis: %s tel: %s anniversaire: %d",
                nom, prenom, numeroPermis, telephone, anneeNaissance);
    }

    /**
     * Deux clients sont égaux s'ils ont le même numéro de permis.
     *
     * @param obj l'objet à comparer
     * @return true si les numéros de permis sont identiques
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Client autre = (Client) obj;
        return this.numeroPermis.equals(autre.numeroPermis);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.numeroPermis);
    }
}




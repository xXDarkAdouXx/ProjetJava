package clients;

import vehicules.Vehicule;

import java.util.Objects;

public class Client {
    private String nom;
    private String prenom;
    private String numeroPermis;
    private String telephone;
    private int anneeNaissance;
    private static int compteurClients = 0;

    public Client() {
        this("N/A", "N/A", "N/A", "N/A", 2000);
        System.out.println("Constructeur par défaut appelé");
    }

    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
        compteurClients++;
        System.out.println("Constructeur d'initialisation appelé");
    }

    public Client(Client c) {
        this.nom = c.nom;
        this.prenom = c.prenom;
        this.numeroPermis = c.numeroPermis;
        this.telephone = c.telephone;
        this.anneeNaissance = c.anneeNaissance;
        compteurClients++;
        System.out.println("Constructeur de copie appelé");
    }

    public int calculerAge(int anneeCourante) {
        return anneeCourante - anneeNaissance;
    }

    public void afficherInfos() {
        System.out.println("Client{nom='" + this.nom + "', prenom='" + this.prenom
                + "', permis='" + this.numeroPermis + "', tel='" + this.telephone
                + "', anneeNaissance=" + this.anneeNaissance + "}");
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getTelephone() {
        return telephone;
    }

    public int getAnneeNaissance() {
        return anneeNaissance;
    }

    public String getNumeroPermis() {
        return numeroPermis;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public static int getCompteurClients() {
        return compteurClients;
    }

    public double calculerRemise() {
        return 0.0;
    }

    @Override
    public String toString() {
        return String.format("%s %s - permis: %s tel: %s anniversaire: %d",
                nom, prenom, numeroPermis, telephone, anneeNaissance);
    }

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




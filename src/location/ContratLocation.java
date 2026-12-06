package location;

import clients.Client;
import vehicules.Vehicule;

import java.util.Objects;

/**
 * Contrat de location reliant un client, un véhicule et une période.
 * Deux contrats sont égaux s'ils ont le même client, le même véhicule et la même date de début.
 */
public class ContratLocation {
    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;


    /**
     * Crée un contrat et réserve le véhicule (état LOUE).
     * La disponibilité doit avoir été vérifiée au préalable par l'agence.
     *
     * @param c          le client
     * @param v          le véhicule loué
     * @param dateDebut  numéro du jour de début (1 à 365)
     * @param dureeJours durée de la location en jours
     */
    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours){
        this.client = c;
        this.vehicule = v;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.cloture = false;
        vehicule.reserver(client, dureeJours);
    }

    /**
     * Calcule le montant du contrat : tarif de la catégorie x (1 - remise du client).
     *
     * @return le montant total en euros
     */
    public double calculerMontantTotal(){
        return vehicule.calculerTarifLocation(dureeJours) * (1 - client.calculerRemise());
    }

    /** Clôture le contrat et rend le véhicule disponible. */
    public void cloturerContrat(){
        this.cloture = true;
        vehicule.libererReservation();
    }

    /**
     * Retourne le client du contrat.
     *
     * @return le client
     */
    public Client getClient() {
        return client;
    }

    /**
     * Retourne le jour de début.
     *
     * @return le numéro du jour de début
     */
    public int getDateDebut() {
        return dateDebut;
    }

    /**
     * Retourne la durée de la location.
     *
     * @return la durée en jours
     */
    public int getDureeJours() {
        return dureeJours;
    }

    /**
     * Retourne le véhicule loué.
     *
     * @return le véhicule
     */
    public Vehicule getVehicule() {
        return vehicule;
    }

    /**
     * Indique si le contrat est clôturé.
     *
     * @return true si le contrat est clôturé
     */
    public boolean isCloture() {
        return cloture;
    }

    @Override
    public String toString() {
        return String.format("Contrat [%s %s -> %s] jour %d, %d jours - %.2f %s - %s",
                client.getPrenom(), client.getNom(), vehicule.getImmatriculation(),
                dateDebut, dureeJours, calculerMontantTotal(), Vehicule.DEVISE,
                cloture ? "CLÔTURÉ" : "EN COURS");
    }

    /**
     * Deux contrats sont égaux s'ils ont le même client, le même véhicule et la même date de début.
     *
     * @param obj l'objet à comparer
     * @return true si les trois critères sont identiques
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ContratLocation autre = (ContratLocation) obj;
        return this.client.equals(autre.client)
                && this.vehicule.equals(autre.vehicule)
                && this.dateDebut == autre.dateDebut;
    }

    @Override
    public int hashCode() {
        return Objects.hash(client, vehicule, dateDebut);
    }

}

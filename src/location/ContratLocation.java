package location;

import clients.Client;
import vehicules.Vehicule;

import java.util.Objects;

public class ContratLocation {
    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;


    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours){
        this.client = c;
        this.vehicule = v;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.cloture = false;
        vehicule.reserver(client, dureeJours);
    }

    public double calculerMontantTotal(){
        return vehicule.calculerTarifLocation(dureeJours) * (1 - client.calculerRemise());
    }

    public void cloturerContrat(){
        this.cloture = true;
        vehicule.libererReservation();
    }

    public Client getClient() {
        return client;
    }

    public int getDateDebut() {
        return dateDebut;
    }

    public int getDureeJours() {
        return dureeJours;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }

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

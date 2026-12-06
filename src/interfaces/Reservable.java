package interfaces;

import clients.Client;

/** Capacité d'un élément à être réservé par un client. */
public interface Reservable {
    /**
     * Indique si l'élément peut être réservé.
     *
     * @return true si l'élément est disponible
     */
    boolean estDisponiblePourReservation();
    /**
     * Réserve l'élément pour un client.
     *
     * @param client     le client qui réserve
     * @param dureeJours la durée de la réservation en jours
     */
    void reserver(Client client, int dureeJours);
    /** Libère la réservation et rend l'élément disponible. */
    void libererReservation();
}

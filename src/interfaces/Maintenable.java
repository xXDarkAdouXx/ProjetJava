package interfaces;

/** Capacité d'un véhicule à nécessiter un entretien périodique selon son kilométrage. */
public interface Maintenable {
    /** Nombre de kilomètres entre deux entretiens. */
    int KM_ENTRE_ENTRETIENS = 10000;
    /**
     * Fixe le kilométrage du prochain entretien.
     *
     * @param kmProchainEntretien kilométrage auquel l'entretien devra être fait
     */
    void planifierEntretien(int kmProchainEntretien);
    /**
     * Indique si le véhicule a atteint le seuil d'entretien.
     *
     * @return true si le kilométrage atteint ou dépasse le prochain entretien
     */
    boolean necessiteEntretien();
    /**
     * Effectue l'entretien : passage en maintenance, journalisation,
     * planification du prochain entretien, puis retour à l'état disponible.
     */
    void effectuerEntretien();
}

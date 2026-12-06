package interfaces;

/**
 * Capacité d'un élément à être assuré.
 * Le taux de base sert au calcul de la prime journalière.
 */
public interface Assurable {
    /** Taux de base appliqué au tarif journalier pour calculer la prime (3 %). */
    double TAUX_BASE_ASSURANCE = 0.03;
    /**
     * Calcule la prime d'assurance journalière.
     *
     * @return la prime journalière en euros
     */
    double calculerPrimeAssurance();
    /**
     * Indique si une assurance a été souscrite.
     *
     * @return true si l'élément est assuré, false sinon
     */
    boolean estAssure();
    /**
     * Souscrit une assurance avec la franchise indiquée.
     *
     * @param montantFranchise montant de la franchise en euros
     */
    void souscrireAssurance(double montantFranchise);
}
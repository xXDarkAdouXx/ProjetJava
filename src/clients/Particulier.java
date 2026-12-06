package clients;


/** Client particulier. Bénéficie d'une remise de 5 %. */
public class Particulier  extends Client{
    private boolean estAssurePlusUnAn;

    /** Crée un particulier par défaut. */
    public Particulier(){
        this("N/A","N/A","N/A","N/A", 2000, false);
        System.out.println("Constructeur par défaut Particulier appelé");
    }

    /**
     * Crée un particulier.
     *
     * @param nom               nom
     * @param prenom            prénom
     * @param numeroPermis      numéro de permis
     * @param telephone         téléphone
     * @param anneeNaissance    année de naissance
     * @param estAssurePlusUnAn true si le client est assuré depuis plus d'un an
     */
    public Particulier(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, boolean estAssurePlusUnAn){
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.estAssurePlusUnAn = estAssurePlusUnAn;
        System.out.println("Constructeur d'initialisation Particulier appelé");
    }


    /**
     * Remise accordée aux particuliers.
     *
     * @return 0.05 (5 %)
     */
    @Override
    public double calculerRemise() {
        return 0.05;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" - est assuré plus d'un an: %s",
                estAssurePlusUnAn ? "oui" : "non");
    }
}

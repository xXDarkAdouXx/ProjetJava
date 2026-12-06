package clients;


/** Client professionnel. Bénéficie d'une remise de 10 %. */
public class Entreprise extends Client{
    private String raisonSociale;
    private String siret;

    /** Crée une entreprise par défaut. */
    public Entreprise(){
        this("N/A","N/A","N/A","N/A", 2000,"N/A","N/A" );
        System.out.println("Constructeur par défaut Entreprise appelé");
    }

    /**
     * Crée une entreprise cliente.
     *
     * @param nom            nom du représentant
     * @param prenom         prénom du représentant
     * @param numeroPermis   numéro de permis
     * @param telephone      téléphone
     * @param anneeNaissance année de naissance
     * @param raisonSociale  nom de l'entreprise
     * @param siret          numéro SIRET (14 chiffres)
     */
    public Entreprise(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, String raisonSociale, String siret){
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.raisonSociale = raisonSociale;
        this.siret = siret;
        System.out.println("Constructeur d'initialisation Entreprise appelé");
    }


    /**
     * Remise accordée aux entreprises.
     *
     * @return 0.10 (10 %)
     */
    @Override
    public double calculerRemise() {
        return 0.10;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" - raison sociale: %s - siret : %s",
                raisonSociale, siret);
    }
}

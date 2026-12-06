package clients;


public class Entreprise extends Client{
    private String raisonSociale;
    private String siret;

    public Entreprise(){
        this("N/A","N/A","N/A","N/A", 2000,"N/A","N/A" );
        System.out.println("Constructeur par défaut Entreprise appelé");
    }

    public Entreprise(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, String raisonSociale, String siret){
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.raisonSociale = raisonSociale;
        this.siret = siret;
        System.out.println("Constructeur d'initialisation Entreprise appelé");
    }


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

package clients;


public class Particulier  extends Client{
    private boolean estAssurePlusUnAn;

    public Particulier(){
        this("N/A","N/A","N/A","N/A", 2000, false);
        System.out.println("Constructeur par défaut Particulier appelé");
    }

    public Particulier(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, boolean estAssurePlusUnAn){
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.estAssurePlusUnAn = estAssurePlusUnAn;
        System.out.println("Constructeur d'initialisation Particulier appelé");
    }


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

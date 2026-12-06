package location;

import clients.Client;
import interfaces.Maintenable;
import vehicules.*;

/**
 * Classe de gestion centrale de l'agence : flotte, clients et contrats,
 * stockés dans des tableaux à capacité fixe.
 */
public class AgenceLocation {
    private Vehicule[] flotte;
    private Client[] clients;
    private ContratLocation[] contrats;
    private int nbVehicules, nbClients, nbContrats;


    /**
     * Crée une agence vide.
     *
     * @param capV  capacité maximale de véhicules
     * @param capC  capacité maximale de clients
     * @param capCo capacité maximale de contrats
     */
    public AgenceLocation(int capV, int capC, int capCo){
        this.flotte = new Vehicule[capV];
        this.clients = new Client[capC];
        this.contrats = new ContratLocation[capCo];
        this.nbContrats = 0;
        this.nbClients = 0;
        this.nbVehicules = 0;
    }

    /**
     * Recherche un véhicule par son immatriculation.
     *
     * @param immat l'immatriculation recherchée
     * @return le véhicule trouvé, ou null
     */
    public Vehicule rechercherParImmatriculation(String immat){
        for(int i = 0; i < nbVehicules; i++){
            if(flotte[i].getImmatriculation().equals(immat)){
                return flotte[i];
            }
        }
        return null;
    }

    /** Affiche uniquement les véhicules disponibles. */
    public void afficherVehiculesDisponibles(){
        for(int i=0; i<nbVehicules; i++){
            if(flotte[i].isDisponible()){
                System.out.println(flotte[i]);
            }
        }
    }

    /**
     * Crée et enregistre un contrat de location.
     *
     * @param c         le client
     * @param v         le véhicule à louer
     * @param dateDebut numéro du jour de début
     * @param duree     durée en jours
     * @return le contrat créé, ou null si le véhicule n'est pas disponible ou si le tableau est plein
     */
    public ContratLocation louerVehicule(Client c, Vehicule v, int dateDebut, int duree){
        if(!v.isDisponible()){
            System.out.println("le véhicule que vous avez choisi n'est pas disponible pour le moment.");
            return null;
        }
        if(nbContrats >= contrats.length){
            System.out.println("Nombre maximal de contrat atteint.");
            return null;
        }
        ContratLocation contrat = new ContratLocation(c,v,dateDebut,duree);

        contrats[nbContrats] = contrat;
        nbContrats++;
        return contrat;
    }


    /**
     * Affiche les statistiques de l'agence : chiffre d'affaires (contrats clôturés),
     * taux d'occupation et nombre de véhicules à réviser.
     */
    public void afficherStatistiques() {
        System.out.println("Statistiques de l'agence");


        double chiffreAffaires = 0;
        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].isCloture()) {
                chiffreAffaires += contrats[i].calculerMontantTotal();
            }
        }


        int loues = 0;
        int aReviser = 0;
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getEtat() == EtatVehicule.LOUE) {
                loues++;
            }
            if (flotte[i] instanceof Maintenable) {
                Maintenable m = (Maintenable) flotte[i];
                if (m.necessiteEntretien()) {
                    aReviser++;
                }
            }
        }


        double tauxOccupation = 0;
        if (nbVehicules > 0) {
            tauxOccupation = (double) loues / nbVehicules * 100;
        }

        System.out.println(String.format("Chiffre d'affaires : %.2f %s", chiffreAffaires, Vehicule.DEVISE));
        System.out.println(String.format("Taux d'occupation : %.1f %% (%d / %d véhicules loués)",
                tauxOccupation, loues, nbVehicules));
        System.out.println("Véhicules à réviser : " + aReviser);
    }

    /** Affiche le nombre de véhicules de chaque catégorie (avec instanceof). */
    public void compterVehiculesParCategorie(){
        int nbVoitures = 0;
        int nbMotos = 0;
        int nbUtilitaires = 0;
        int nbLuxe = 0;

        for (int i = 0; i < nbVehicules; i++) {
            Vehicule v = flotte[i];
            if (v instanceof VehiculeLuxe) {
                nbLuxe++;
            } else if (v instanceof Voiture) {
                nbVoitures++;
            } else if (v instanceof Moto) {
                nbMotos++;
            } else if (v instanceof Utilitaire) {
                nbUtilitaires++;
            }

        }
        System.out.println("Voitures : " + nbVoitures);
        System.out.println("Motos : " + nbMotos);
        System.out.println("Véhicules de luxe : " + nbLuxe);
        System.out.println("Utilitaires : " + nbUtilitaires);
    }

    /**
     * Ajoute un véhicule à la flotte.
     *
     * @param v le véhicule à ajouter
     * @return true si ajouté, false si la flotte est pleine ou si le véhicule existe déjà
     */
    public boolean ajouterVehicule(Vehicule v){
        if(nbVehicules>= flotte.length){
            System.out.println("Erreur : flotte pleine.");
            return false;
        }
        for(int i=0 ; i< nbVehicules; i++){
            if (flotte[i].equals(v)) {
                System.out.println("Erreur : le véhicule " + v.getImmatriculation() + " existe déjà.");
                return false;
            }

        }
        flotte[nbVehicules] = v;
        nbVehicules++;
        return true;
    }

    /**
     * Ajoute un client.
     *
     * @param c le client à ajouter
     * @return true si ajouté, false si le tableau est plein ou si le permis existe déjà
     */
    public boolean ajouterClient(Client c){
        if(nbClients >= clients.length){
            System.out.println("Erreur: nombre de clients plein");
            return false;
        }

        if (rechercherClientParPermis(c.getNumeroPermis()) != null) {
            System.out.println("Erreur : un client avec ce permis existe déjà.");
            return false;
        }

        clients[nbClients] = c;
        nbClients++;
        return true;
    }

    /**
     * Recherche un client par son numéro de permis.
     *
     * @param numeroPermis le numéro de permis recherché
     * @return le client trouvé, ou null
     */
    public Client rechercherClientParPermis(String numeroPermis){
        for(int i=0; i<nbClients; i++){
            if(clients[i].getNumeroPermis().equals(numeroPermis)){
                return clients[i];
            }
        }
        return null;
    }


    /**
     * Clôture le contrat en cours du véhicule.
     *
     * @param immat immatriculation du véhicule rendu
     * @return true si un contrat en cours a été clôturé, false sinon
     */
    public boolean retournerVehicule(String immat){
        for(int i=0 ; i < nbContrats; i++){
            if(contrats[i].getVehicule().getImmatriculation().equals(immat) && !contrats[i].isCloture()){
                contrats[i].cloturerContrat();
                return true;
            }
        }
        return false;
    }

    /** Affiche tous les véhicules de la flotte (toString polymorphe). */
    public void afficherFlotte(){
        for(int i=0; i<nbVehicules; i++){
            System.out.println(flotte[i]);
        }
    }


    /** Affiche les véhicules Maintenable ayant atteint leur seuil d'entretien. */
    public void afficherVehiculesAEntretenir(){
        int compteur = 0;
        for(int i=0; i<nbVehicules; i++){
            if(flotte[i] instanceof Maintenable){
                Maintenable m = (Maintenable) flotte[i];
                if(m.necessiteEntretien()){
                    System.out.println(flotte[i]);
                    compteur++;
                }
            }
        }
        if (compteur == 0) {
            System.out.println("Aucun véhicule à entretenir.");
        }
    }


    /**
     * Effectue l'entretien d'un véhicule s'il est Maintenable.
     *
     * @param immat immatriculation du véhicule
     * @return true si l'entretien a été effectué, false sinon
     */
    public boolean effectuerEntretien(String immat){
        Vehicule v = rechercherParImmatriculation(immat);

        if (v == null) {
            System.out.println("error: Le véhicule choisi n'existe pas.");
            return false;
        }

        if(v instanceof Maintenable){
            Maintenable m = (Maintenable) v;
            m.effectuerEntretien();
            return true;

        }else{
            System.out.println("error: Le véhicule choisi n'est pas maintenable");
            return false;
        }
    }



    /** Affiche les véhicules regroupés selon leur catégorie (avec getCategorie()). */
    public void afficherCatalogueParCategorie() {
        String[] categories = {"Voiture", "Moto", "Utilitaire", "VehiculeLuxe"};

        for (int i = 0; i < categories.length; i++) {
            System.out.println(categories[i]);
            int compteur = 0;

            for (int f = 0; f < nbVehicules; f++) {
                if (flotte[f].getCategorie().equals(categories[i])) {
                    System.out.println(flotte[f]);
                    compteur++;
                }
            }

            if (compteur == 0) {
                System.out.println("(aucun véhicule)");
            }
        }
    }

    /**
     * Affiche tous les contrats d'un client.
     *
     * @param numeroPermis numéro de permis du client
     */
    public void afficherHistoriqueClient(String numeroPermis){
        int compteur =0;
        for(int i=0; i<nbContrats;i++){
            if(contrats[i].getClient().getNumeroPermis().equals(numeroPermis)){
                System.out.println(contrats[i].toString());
                compteur++;
            }
        }
        if(compteur==0){
            System.out.println("ce numero de permis n'a pas encore eu de contrat de location.");
        }
    }

}

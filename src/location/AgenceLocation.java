package location;

import clients.Client;
import interfaces.Maintenable;
import vehicules.*;

public class AgenceLocation {
    private Vehicule[] flotte;
    private Client[] clients;
    private ContratLocation[] contrats;
    private int nbVehicules, nbClients, nbContrats;


    public AgenceLocation(int capV, int capC, int capCo){
        this.flotte = new Vehicule[capV];
        this.clients = new Client[capC];
        this.contrats = new ContratLocation[capCo];
        this.nbContrats = 0;
        this.nbClients = 0;
        this.nbVehicules = 0;
    }

    public Vehicule rechercherParImmatriculation(String immat){
        for(int i = 0; i < nbVehicules; i++){
            if(flotte[i].getImmatriculation().equals(immat)){
                return flotte[i];
            }
        }
        return null;
    }

    public void afficherVehiculesDisponibles(){
        for(int i=0; i<nbVehicules; i++){
            if(flotte[i].isDisponible()){
                System.out.println(flotte[i]);
            }
        }
    }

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


    public void afficherStatistiques(){
        double chiffreAffaires = 0;
        for(int i=0; i< nbContrats; i++){
            if(contrats[i].isCloture()){
                chiffreAffaires += contrats[i].calculerMontantTotal();
            }
        }
        System.out.println(String.format("Chiffre d'affaires : %.2f %s", chiffreAffaires, Vehicule.DEVISE));
    }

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

    public Client rechercherClientParPermis(String numeroPermis){
        for(int i=0; i<nbClients; i++){
            if(clients[i].getNumeroPermis().equals(numeroPermis)){
                return clients[i];
            }
        }
        return null;
    }


    public boolean retournerVehicule(String immat){
        for(int i=0 ; i < nbContrats; i++){
            if(contrats[i].getVehicule().getImmatriculation().equals(immat) && !contrats[i].isCloture()){
                contrats[i].cloturerContrat();
                return true;
            }
        }
        return false;
    }

    public void afficherFlotte(){
        for(int i=0; i<nbVehicules; i++){
            System.out.println(flotte[i]);
        }
    }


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



    public void afficherCatalogueParCategorie() {
        String[] categories = {"Voiture", "Moto", "Utilitaire", "VehiculeLuxe"};

        for (int i = 0; i < categories.length; i++) {
            System.out.println(categories[i]);
            int compteur = 0;

            for (int f = 0; f < nbVehicules; f++) {
                if (flotte[i].getCategorie().equals(categories[i])) {
                    System.out.println(flotte[f]);
                    compteur++;
                }
            }

            if (compteur == 0) {
                System.out.println("(aucun véhicule)");
            }
        }
    }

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

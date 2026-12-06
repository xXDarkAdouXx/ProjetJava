package test;

import clients.*;
import location.*;
import vehicules.*;

/**
 * Scénario de test complet de l'agence (étape 5) :
 * ajouts, refus, location, statistiques, entretien, retour et historique.
 */
public class TestAgence {

    /**
     * Lance le scénario de test.
     *
     * @param args non utilisé
     */
    public static void main(String[] args) {


        System.out.println("===== 1. Création de l'agence =====");
        AgenceLocation agence = new AgenceLocation(5, 3, 10);

        System.out.println("\n===== 2. Ajout des clients =====");
        Particulier lucas = new Particulier("Martin", "Lucas", "19AB45678", "0612345678", 1998, true);
        Entreprise paul = new Entreprise("Durand", "Paul", "22CD99999", "0611111111", 1980,
                "Durand Transports", "12345678900012");
        System.out.println("Ajout Lucas : " + agence.ajouterClient(lucas));
        System.out.println("Ajout Paul  : " + agence.ajouterClient(paul));

        Particulier doublon = new Particulier("Autre", "Nom", "19AB45678", "0700000000", 2000, false);
        System.out.println("Ajout doublon (même permis) : " + agence.ajouterClient(doublon));


        System.out.println("\n===== 3. Ajout des véhicules =====");
        Voiture peugeot = new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false);
        Moto yamaha = new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689);
        Utilitaire master = new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200);
        VehiculeLuxe mercedes = new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence",
                true, true, new String[]{"WiFi", "Bar"});
        Voiture yaris = new Voiture("AA-555-BB", "Toyota", "Yaris", 32.0, 5, "Hybride", true);

        yamaha.rouler(12000);

        System.out.println("Ajout Peugeot  : " + agence.ajouterVehicule(peugeot));
        Voiture copiePeugeot = new Voiture("AA-111-BB", "Autre", "Voiture", 10.0, 5, "Diesel", false);
        System.out.println("Ajout doublon (même immatriculation) : " + agence.ajouterVehicule(copiePeugeot));
        System.out.println("Ajout Yamaha   : " + agence.ajouterVehicule(yamaha));
        System.out.println("Ajout Master   : " + agence.ajouterVehicule(master));
        System.out.println("Ajout Mercedes : " + agence.ajouterVehicule(mercedes));
        System.out.println("Ajout Yaris    : " + agence.ajouterVehicule(yaris));

        Moto enTrop = new Moto("AA-666-BB", "Honda", "CB125", 25.0, 125);
        System.out.println("Ajout d'un 6e véhicule (flotte pleine) : " + agence.ajouterVehicule(enTrop));

        System.out.println("\n===== 4. Flotte complète =====");
        agence.afficherFlotte();

        System.out.println("\n===== Comptage par catégorie (instanceof) =====");
        agence.compterVehiculesParCategorie();

        System.out.println("\n===== Catalogue par catégorie (getCategorie) =====");
        agence.afficherCatalogueParCategorie();


        System.out.println("\n===== 5. Recherches =====");
        System.out.println("Recherche AA-333-BB : " + agence.rechercherParImmatriculation("AA-333-BB"));
        System.out.println("Recherche ZZ-000-ZZ : " + agence.rechercherParImmatriculation("ZZ-000-ZZ"));
        System.out.println("Recherche permis 22CD99999 : " + agence.rechercherClientParPermis("22CD99999"));
        System.out.println("Recherche permis inconnu : " + agence.rechercherClientParPermis("00XX00000"));


        System.out.println("\n===== 6. Locations =====");
        ContratLocation c1 = agence.louerVehicule(lucas, peugeot, 10, 7);
        System.out.println("Contrat 1 : " + c1);

        ContratLocation c2 = agence.louerVehicule(paul, master, 12, 3);
        System.out.println("Contrat 2 : " + c2);

        System.out.println("\nLocation d'un véhicule déjà loué :");
        ContratLocation refus = agence.louerVehicule(paul, peugeot, 15, 2);
        System.out.println("Résultat : " + refus);

        System.out.println("\n===== Véhicules disponibles (Peugeot et Master absents) =====");
        agence.afficherVehiculesDisponibles();

        System.out.println("\n===== Statistiques après 2 locations (CA = 0, aucun contrat clôturé) =====");
        agence.afficherStatistiques();


        System.out.println("\n===== 7. Entretien =====");
        agence.afficherVehiculesAEntretenir();
        System.out.println("Entretien AA-222-BB : " + agence.effectuerEntretien("AA-222-BB"));
        System.out.println("Entretien véhicule inconnu : " + agence.effectuerEntretien("ZZ-000-ZZ"));
        agence.afficherVehiculesAEntretenir();


        System.out.println("\n===== 8. Retours =====");
        System.out.println("Retour Peugeot : " + agence.retournerVehicule("AA-111-BB"));
        System.out.println("Retour Peugeot à nouveau : " + agence.retournerVehicule("AA-111-BB"));
        System.out.println("Retour Master : " + agence.retournerVehicule("AA-333-BB"));
        System.out.println("État de la Peugeot : " + peugeot.getEtat());


        System.out.println("\n===== 9. Statistiques finales (CA des 2 contrats clôturés) =====");
        agence.afficherStatistiques();

        System.out.println("\n===== Historique de Lucas =====");
        agence.afficherHistoriqueClient("19AB45678");

        System.out.println("\n===== Historique d'un permis sans contrat =====");
        agence.afficherHistoriqueClient("00XX00000");
    }
}

package app;

import clients.*;
import location.*;
import vehicules.*;

import java.util.Scanner;


public class MenuPrincipal {
    private static final Scanner sc = new Scanner(System.in);
    private static final AgenceLocation agence = new AgenceLocation(20, 20, 50);

    public static void main(String[] args) {
        chargerDonneesDemo();

        int choix;
        do {
            afficherMenu();
            choix = lireEntier("Votre choix : ", 0, 10);

            switch (choix) {
                case 1:  ajouterVehicule(); break;
                case 2:  ajouterClient(); break;
                case 3:  louerVehicule(); break;
                case 4:  retournerVehicule(); break;
                case 5:  agence.afficherFlotte(); break;
                case 6:  agence.afficherVehiculesDisponibles(); break;
                case 7:  agence.afficherVehiculesAEntretenir(); break;
                case 8:  effectuerEntretien(); break;
                case 9:  agence.afficherStatistiques(); break;
                case 10: agence.afficherCatalogueParCategorie(); break;
                case 0:  System.out.println("Au revoir !"); break;
                default: System.out.println("Option inconnue.");
            }
        } while (choix != 0);

        sc.close();
    }


    private static void afficherMenu() {
        System.out.println("\n========== AUTOLOC PRO ==========");
        System.out.println("1. Ajouter un véhicule");
        System.out.println("2. Ajouter un client");
        System.out.println("3. Louer un véhicule");
        System.out.println("4. Retourner un véhicule");
        System.out.println("5. Afficher la flotte complète");
        System.out.println("6. Afficher les véhicules disponibles");
        System.out.println("7. Afficher les véhicules à entretenir");
        System.out.println("8. Effectuer l'entretien d'un véhicule");
        System.out.println("9. Afficher les statistiques de l'agence");
        System.out.println("10. Afficher le catalogue par catégorie");
        System.out.println("0. Quitter");
    }


    private static void chargerDonneesDemo() {
        Particulier p = new Particulier("Martin", "Lucas", "19AB45678", "0612345678", 1998, true);
        Entreprise e = new Entreprise("Durand", "Paul", "22CD99999", "0611111111", 1980,
                "Durand Transports", "12345678900012");
        agence.ajouterClient(p);
        agence.ajouterClient(e);

        Moto moto = new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689);
        moto.rouler(12000);

        agence.ajouterVehicule(new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false));
        agence.ajouterVehicule(moto);
        agence.ajouterVehicule(new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200));
        agence.ajouterVehicule(new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence",
                true, true, new String[]{"WiFi", "Bar"}));
        agence.ajouterVehicule(new Voiture("AA-555-BB", "Toyota", "Yaris", 32.0, 5, "Hybride", true));

        System.out.println("\n===== Jeu de données de démonstration =====");
        System.out.println("Clients :");
        System.out.println("  " + p);
        System.out.println("  " + e);
        System.out.println("Véhicules :");
        agence.afficherFlotte();
    }

    private static void ajouterVehicule() {
        System.out.println("Catégorie : 1. Voiture  2. Moto  3. Utilitaire  4. Véhicule de luxe");
        int type = lireEntier("Choix : ", 1, 4);

        String immat = lireTexte("Immatriculation : ");
        String marque = lireTexte("Marque : ");
        String modele = lireTexte("Modèle : ");
        double tarif = lireDouble("Tarif journalier : ", 0);

        Vehicule v;
        if (type == 1) {
            int places = lireEntier("Nombre de places : ", 1, 9);
            String carburant = lireTexte("Carburant : ");
            boolean auto = lireOuiNon("Boîte automatique ? (o/n) : ");
            v = new Voiture(immat, marque, modele, tarif, places, carburant, auto);
        } else if (type == 2) {
            int cylindree = lireEntier("Cylindrée (cm3) : ", 50, 3000);
            v = new Moto(immat, marque, modele, tarif, cylindree);
        } else if (type == 3) {
            double volume = lireDouble("Volume de chargement (m3) : ", 0);
            double capacite = lireDouble("Capacité de charge (kg) : ", 0);
            v = new Utilitaire(immat, marque, modele, tarif, volume, capacite);
        } else {
            int places = lireEntier("Nombre de places : ", 1, 9);
            String carburant = lireTexte("Carburant : ");
            boolean auto = lireOuiNon("Boîte automatique ? (o/n) : ");
            boolean chauffeur = lireOuiNon("Chauffeur inclus ? (o/n) : ");
            String[] options = lireTexte("Options (séparées par des virgules) : ").split(",");
            v = new VehiculeLuxe(immat, marque, modele, tarif, places, carburant, auto, chauffeur, options);
        }

        if (agence.ajouterVehicule(v)) {
            System.out.println("Véhicule ajouté : " + v);
        }
    }

    private static void ajouterClient() {
        System.out.println("Type : 1. Particulier  2. Entreprise");
        int type = lireEntier("Choix : ", 1, 2);

        String nom = lireTexte("Nom : ");
        String prenom = lireTexte("Prénom : ");
        String permis = lireTexte("Numéro de permis : ");
        String tel = lireTexte("Téléphone : ");
        int annee = lireEntier("Année de naissance : ", 1900, 2008);

        Client c;
        if (type == 1) {
            boolean assure = lireOuiNon("Assuré depuis plus d'un an ? (o/n) : ");
            c = new Particulier(nom, prenom, permis, tel, annee, assure);
        } else {
            String raison = lireTexte("Raison sociale : ");
            String siret = lireTexte("SIRET : ");
            c = new Entreprise(nom, prenom, permis, tel, annee, raison, siret);
        }

        if (agence.ajouterClient(c)) {
            System.out.println("Client ajouté : " + c);
        }
    }


    private static void louerVehicule() {
        Client c = agence.rechercherClientParPermis(lireTexte("Numéro de permis du client : "));
        if (c == null) {
            System.out.println("Erreur : client introuvable.");
            return;
        }

        Vehicule v = agence.rechercherParImmatriculation(lireTexte("Immatriculation du véhicule : "));
        if (v == null) {
            System.out.println("Erreur : véhicule introuvable.");
            return;
        }

        int dateDebut = lireEntier("Jour de début (1-365) : ", 1, 365);
        int duree = lireEntier("Durée (jours) : ", 1, 365);

        ContratLocation contrat = agence.louerVehicule(c, v, dateDebut, duree);
        if (contrat != null) {
            System.out.println("Contrat créé : " + contrat);
        }
    }


    private static void retournerVehicule() {
        String immat = lireTexte("Immatriculation du véhicule rendu : ");
        if (agence.retournerVehicule(immat)) {
            System.out.println("Véhicule " + immat + " rendu, contrat clôturé.");
        } else {
            System.out.println("Erreur : aucun contrat en cours pour " + immat + ".");
        }
    }


    private static void effectuerEntretien() {
        String immat = lireTexte("Immatriculation du véhicule : ");
        if (agence.effectuerEntretien(immat)) {
            System.out.println("Entretien effectué.");
        }
    }



    private static int lireEntier(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            if (sc.hasNextInt()) {
                int valeur = sc.nextInt();
                sc.nextLine();
                if (valeur >= min && valeur <= max) {
                    return valeur;
                }
                System.out.println("Erreur : la valeur doit être entre " + min + " et " + max + ".");
            } else {
                System.out.println("Erreur : veuillez saisir un nombre entier.");
                sc.nextLine();
            }
        }
    }


    private static double lireDouble(String message, double min) {
        while (true) {
            System.out.print(message);
            if (sc.hasNextDouble()) {
                double valeur = sc.nextDouble();
                sc.nextLine();
                if (valeur >= min) {
                    return valeur;
                }
                System.out.println("Erreur : la valeur doit être supérieure ou égale à " + min + ".");
            } else {
                System.out.println("Erreur : veuillez saisir un nombre.");
                sc.nextLine();
            }
        }
    }


    private static String lireTexte(String message) {
        while (true) {
            System.out.print(message);
            String texte = sc.nextLine().trim();
            if (!texte.isEmpty()) {
                return texte;
            }
            System.out.println("Erreur : la saisie ne peut pas être vide.");
        }
    }


    private static boolean lireOuiNon(String message) {
        while (true) {
            String rep = lireTexte(message).toLowerCase();
            if (rep.equals("o")) return true;
            if (rep.equals("n")) return false;
            System.out.println("Erreur : répondez par o ou n.");
        }
    }
}
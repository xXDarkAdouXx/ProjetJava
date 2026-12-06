package test;

import clients.Client;
import interfaces.Maintenable;
import vehicules.*;

import java.util.Scanner;

public class TestVehicules {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.println("===== ÉTAPE 1 : constructeurs =====");
        Vehicule v1 = new Voiture();
        v1.afficherInfos();

        System.out.print("Marque du véhicule : ");
        String marque = sc.nextLine();
        System.out.print("Modèle du véhicule : ");
        String modele = sc.nextLine();

        Voiture v2 = new Voiture("AB-123-CD", marque, modele, 35.0, 5, "Essence", false);
        v2.afficherInfos();

        v2.rouler(250);
        System.out.print("Après 250 km : ");
        v2.afficherInfos();

        Voiture v3 = new Voiture(v2);
        v3.afficherInfos();


        System.out.println("\n===== ÉTAPE 2 : == vs equals() =====");
        Vehicule a = new Voiture("XX-000-YY", "Peugeot", "208", 40.0, 5, "Essence", false);
        Vehicule b = new Voiture("XX-000-YY", "Citroën", "C3", 38.0, 5, "Diesel", true);
        System.out.println("a == b      : " + (a == b));       // false
        System.out.println("a.equals(b) : " + a.equals(b));    // true

        System.out.println("\n===== ÉTAPE 2 : parc de 3 véhicules =====");
        Vehicule[] parc = {
                new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false),
                new Moto("AA-222-BB", "Honda", "CB125", 25.0, 125),
                new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200)
        };
        for (Vehicule v : parc) {
            System.out.println(v);
        }

        System.out.println("\n===== ÉTAPE 2 : compteur =====");
        System.out.println("Véhicules créés : " + Vehicule.getCompteurVehicules());   // 8

        System.out.println("\n===== ÉTAPE 2 : validation des setters =====");
        v2.setTarifJournalier(-10);
        v2.setKilometrage(-5);
        System.out.println(v2);


        System.out.println("\n===== ÉTAPE 3 : flotte polymorphe =====");
        Vehicule[] flotte = {
                new Voiture("BB-111-CC", "Peugeot", "308", 45.0, 5, "Essence", false),
                new Moto("BB-222-CC", "Yamaha", "MT-07", 30.0, 689),
                new Utilitaire("BB-333-CC", "Renault", "Master", 60.0, 12.0, 1200),
                new VehiculeLuxe("BB-444-CC", "Mercedes", "Classe S", 250.0, 4, "Essence", true,
                        true, new String[]{"WiFi", "Bar"})
        };

        for (Vehicule v : flotte) {
            System.out.println(v);
            if (v instanceof Moto) {
                Moto m = (Moto) v;
                System.out.println("  Permis A2/A requis : " + m.necessitePermisA2OuA());
            }
            if (v instanceof Utilitaire) {
                Utilitaire u = (Utilitaire) v;
                System.out.println("  Peut transporter 1000 kg : " + u.peutTransporter(1000));
            }
        }


        System.out.println("\n===== ÉTAPE 4 : tarifs de location =====");
        for (Vehicule v : flotte) {
            System.out.println(v.getCategorie() + " : 3 jours = " + v.calculerTarifLocation(3)
                    + " EUR / 7 jours = " + v.calculerTarifLocation(7) + " EUR");
        }

        System.out.println("\n===== ÉTAPE 4 : assurance (Assurable) =====");
        Vehicule assu = flotte[0];
        System.out.println("Assuré ? " + assu.estAssure());                         // false
        System.out.println("Prime journalière : " + assu.calculerPrimeAssurance()); // 1.35
        assu.souscrireAssurance(500);
        System.out.println("Assuré ? " + assu.estAssure());                         // true

        System.out.println("\n===== ÉTAPE 4 : réservation (Reservable) =====");
        Client client = new Client("Martin", "Lucas", "19AB45678", "0612345678", 1998);
        Vehicule resa = flotte[0];
        System.out.println("Disponible ? " + resa.estDisponiblePourReservation());  // true
        resa.reserver(client, 3);
        System.out.println("Après réservation : " + resa);                          // LOUE
        System.out.println("Disponible ? " + resa.estDisponiblePourReservation());  // false
        resa.libererReservation();
        System.out.println("Après libération : " + resa);                           // DISPONIBLE

        System.out.println("\n===== ÉTAPE 4 : entretien (Maintenable) =====");
        flotte[1].rouler(12000);   // la moto dépasse 10 000 km

        for (Vehicule v : flotte) {
            if (v instanceof Maintenable) {
                Maintenable m = (Maintenable) v;
                if (m.necessiteEntretien()) {
                    System.out.println("À entretenir : " + v);
                    m.effectuerEntretien();
                    System.out.println("Après entretien, encore nécessaire ? " + m.necessiteEntretien());
                }
            }
        }

        // Vehicule interdit = new Vehicule();// ❌ décommente pour vérifier : Vehicule est abstraite

        sc.close();
    }
}
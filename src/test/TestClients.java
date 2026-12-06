package test;

import clients.Client;

public class TestClients {
    public static void main(String[] args) {


        Client c1 = new Client("Martin", "Lucas", "19AB45678", "0612345678", 1998);
        Client c2 = new Client(c1);

        c1.afficherInfos();
        System.out.println("Âge client 1 : " + c1.calculerAge(2026) + " ans");
        c2.afficherInfos();
        System.out.println("Âge client 2 : " + c2.calculerAge(2026) + " ans");


        System.out.println("\n--- toString() ---");
        System.out.println(c1);


        System.out.println("\n--- Test == vs equals() ---");
        Client x = new Client("Dupont", "Marie", "22CD99999", "0700000000", 2001);
        Client y = new Client("Durand", "Paul",  "22CD99999", "0611111111", 1995);
        System.out.println("x == y      : " + (x == y));
        System.out.println("x.equals(y) : " + x.equals(y));


        System.out.println("\n--- Compteur ---");
        System.out.println("Clients créés : " + Client.getCompteurClients());
    }
}
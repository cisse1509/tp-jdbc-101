package sn.isep.isepcash;

import java.sql.Connection;
import java.sql.DatabaseMetaData;

public class Main {

    public static void main(String[] args) throws Exception {

        ConnexionBD bd = ConnexionBD.depuisFichier("db.properties");

        try (Connection cx = bd.ouvrir()) {

            DatabaseMetaData meta = cx.getMetaData();

            System.out.println("Connecté à "
                    + meta.getDatabaseProductName()
                    + " "
                    + meta.getDatabaseProductVersion());
        }
    }
}
// Afficher tous les comptes
System.out.println("TOUS LES COMPTES :");

for (Compte c : gestion.lister()) {
    System.out.println(c);
}


// Rechercher un compte
System.out.println("RECHERCHE 781112233 :");
System.out.println(gestion.trouver("781112233"));

System.out.println("RECHERCHE 700000000 :");
System.out.println(gestion.trouver("700000000"));


// Comptes STD
System.out.println("COMPTES STD :");

for (Compte c : gestion.listerParType("STD")) {
    System.out.println(c);
}


// Solde minimum
System.out.println("SOLDE >= 100000 :");

for (Compte c : gestion.soldeAuMoins(100000)) {
    System.out.println(c);
}


// Statistiques
System.out.println("STATISTIQUES :");

for (Map.Entry<String, long[]> e :
     gestion.statistiquesParType().entrySet()) {

    System.out.println(
        e.getKey() + " : " +
        e.getValue()[0] + " compte(s), " +
        e.getValue()[1] + " FCFA"
    );
}
System.out.println("Depot sur 761010101 : "
        + gestion.deposer("761010101", 50000) + " ligne(s)");

System.out.println("Depot sur 700000000 : "
        + gestion.deposer("700000000", 50000) + " ligne(s)");

System.out.println("Nouveau titulaire : "
        + gestion.changerTitulaire("701234500", "Fatou Sarr Diallo")
        + " ligne(s)");

System.out.println("Bonus PRM : "
        + gestion.bonusParType("PRM", 1000) + " ligne(s)");

System.out.println("LISTE DES COMPTES :");

for (Compte c : gestion.lister()) {
    System.out.println(c);
}
```
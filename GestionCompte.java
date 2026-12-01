public import java.sql.*;
import java.util.*;// 1. Lister tous les comptes
public List<Compte> lister() throws SQLException {

    String sql = "SELECT * FROM compte ORDER BY numero";

    return selectionner(sql);
}


// 2. Rechercher un compte par son numéro
public Compte trouver(String numero) throws SQLException {

    String sql = "SELECT * FROM compte WHERE numero = '" 
                 + numero + "'";

    List<Compte> comptes = selectionner(sql);

    if (comptes.isEmpty()) {
        return null;
    }

    return comptes.get(0);
}


// 3. Lister les comptes par type
public List<Compte> listerParType(String type) throws SQLException {

    String sql = "SELECT * FROM compte WHERE type = '" 
                 + type + "' ORDER BY solde DESC";

    return selectionner(sql);
}


// 4. Lister les comptes ayant un solde minimum
public List<Compte> soldeAuMoins(long seuil) throws SQLException {

    String sql = "SELECT * FROM compte WHERE solde >= " 
                 + seuil + " ORDER BY numero";

    return selectionner(sql);
}


// 5. Statistiques par type
public Map<String, long[]> statistiquesParType() throws SQLException {

    Map<String, long[]> statistiques = new LinkedHashMap<>();

    String sql = "SELECT type, COUNT(*) AS nombre, " +
                 "SUM(solde) AS total " +
                 "FROM compte GROUP BY type ORDER BY type";

    try (Connection cx = bd.ouvrir();
         Statement st = cx.createStatement();
         ResultSet rs = st.executeQuery(sql)) {

        while (rs.next()) {

            String type = rs.getString("type");
            long nombre = rs.getLong("nombre");
            long total = rs.getLong("total");

            statistiques.put(type, new long[]{nombre, total});
        }
    }

    return statistiques;
}


// Méthode privée pour récupérer les comptes
private List<Compte> selectionner(String sql) throws SQLException {

    List<Compte> comptes = new ArrayList<>();

    try (Connection cx = bd.ouvrir();
         Statement st = cx.createStatement();
         ResultSet rs = st.executeQuery(sql)) {

        while (rs.next()) {

            Compte c = new Compte(
                rs.getString("numero"),
                rs.getString("titulaire"),
                rs.getString("type"),
                rs.getLong("solde")
            );

            comptes.add(c);
        }
    }

    return comptes;
}
 {
    // 1. Déposer de l'argent
public int deposer(String numero, long montant) throws SQLException {

    String sql = "UPDATE compte SET solde = solde + "
            + montant + " WHERE numero = '" + numero + "'";

    return executer(sql);
}


// 2. Changer le titulaire
public int changerTitulaire(String numero, String titulaire)
        throws SQLException {

    String sql = "UPDATE compte SET titulaire = '"
            + titulaire + "' WHERE numero = '" + numero + "'";

    return executer(sql);
}


// 3. Ajouter un bonus par type
public int bonusParType(String type, long bonus)
        throws SQLException {

    String sql = "UPDATE compte SET solde = solde + "
            + bonus + " WHERE type = '" + type + "'";

    return executer(sql);
}
    
}

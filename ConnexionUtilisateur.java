import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class ConnexionUtilisateur {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Identifiant : ");
        String identifiant = sc.nextLine();

        System.out.print("Mot de passe : ");
        String motDePasse = sc.nextLine();

        String sql = "SELECT role FROM comptes WHERE identifiant = ? AND mot_de_passe = ?";

        try {
            Connection conn = ConnexionDB.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, identifiant);
            pstmt.setString(2, motDePasse);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("Connexion reussie ! Role : " + rs.getString("role"));
            } else {
                System.out.println("Identifiant ou mot de passe incorrect.");
            }

            rs.close();
            pstmt.close();
            conn.close();
            sc.close();
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}

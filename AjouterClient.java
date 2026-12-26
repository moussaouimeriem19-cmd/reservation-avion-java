import java.sql.Connection;
import java.sql.PreparedStatement;

public class AjouterClient {
    public static void main(String[] args) {
        String sql = "INSERT INTO clients (nom, prenom, email, numero_passeport) VALUES (?, ?, ?, ?)";

        try {
            Connection conn = ConnexionDB.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "Boudiaf");
            pstmt.setString(2, "Yasmine");
            pstmt.setString(3, "yasmine.boudiaf@email.com");
            pstmt.setString(4, "123456789");

            int lignes = pstmt.executeUpdate();
            System.out.println("Client ajoute (" + lignes + " ligne)");

            pstmt.close();
            conn.close();
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
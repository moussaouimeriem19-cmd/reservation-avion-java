import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class ModifierReservation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("ID de la reservation a modifier : ");
        int idReservation = sc.nextInt();
        sc.nextLine();

        System.out.print("Nouveau statut : ");
        String nouveauStatut = sc.nextLine();

        String sql = "UPDATE reservations SET statut = ? WHERE id_reservation = ?";

        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nouveauStatut);
            pstmt.setInt(2, idReservation);

            int lignes = pstmt.executeUpdate();
            if (lignes > 0) {
                System.out.println("Reservation modifiee (" + lignes + " ligne mise a jour)");
            } else {
                System.out.println("Aucune reservation trouvee avec cet ID.");
            }
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        sc.close();
    }
}

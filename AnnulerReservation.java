import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AnnulerReservation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("ID de la reservation a annuler : ");
        int idReservation = sc.nextInt();

        String sql = "DELETE FROM reservations WHERE id_reservation = ?";

        try {
            Connection conn = ConnexionDB.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idReservation);

            int lignes = pstmt.executeUpdate();
            if (lignes > 0) {
                System.out.println("Reservation annulee (" + lignes + " ligne supprimee)");
            } else {
                System.out.println("Aucune reservation trouvee avec cet ID.");
            }

            pstmt.close();
            conn.close();
            sc.close();
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}

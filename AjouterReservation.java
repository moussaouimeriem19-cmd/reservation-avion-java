import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AjouterReservation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("ID du vol : ");
        int idVol = sc.nextInt();

        System.out.print("ID du passager : ");
        int idPassager = sc.nextInt();

        String sql = "INSERT INTO reservations (id_vol, id_passager, date_reservation, statut) VALUES (?, ?, NOW(), ?)";

        try {
            Connection conn = ConnexionDB.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idVol);
            pstmt.setInt(2, idPassager);
            pstmt.setString(3, "Confirmée");

            int lignes = pstmt.executeUpdate();
            System.out.println("Reservation ajoutee (" + lignes + " ligne)");

            pstmt.close();
            conn.close();
            sc.close();
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class AfficherReservations {
    public static void main(String[] args) {
        String sql = "SELECT * FROM reservations";

        try {
            Connection conn = ConnexionDB.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_reservation") + " | Vol : " +
                    rs.getInt("id_vol") + " | Passager : " +
                    rs.getInt("id_passager") + " | Date : " +
                    rs.getString("date_reservation") + " | Statut : " +
                    rs.getString("statut")
                );
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
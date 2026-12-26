import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class AfficherVols {
    public static void main(String[] args) {
        String sql = "SELECT * FROM vols";

        try {
            Connection conn = ConnexionDB.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                System.out.println(rs.getInt(1) + " | " + rs.getString(2));
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}

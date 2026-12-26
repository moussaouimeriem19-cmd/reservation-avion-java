import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class test {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/reservation_avion";
        String utilisateur = "root";
        String motDePasse = "";
        String sql = "SELECT * FROM clients";

        try {
            Connection conn = DriverManager.getConnection(url, utilisateur, motDePasse);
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
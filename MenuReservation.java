import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class MenuReservation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n=== RESERVATION BILLET D'AVION ===");
            System.out.println("1. Afficher les vols");
            System.out.println("2. Ajouter un client");
            System.out.println("3. Ajouter une reservation");
            System.out.println("4. Afficher les reservations");
            System.out.println("5. Annuler une reservation");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            choix = sc.nextInt();
            sc.nextLine();

            try {
                Connection conn = ConnexionDB.getConnection();

                if (choix == 1) {
                    Statement stmt = conn.createStatement();
                    ResultSet rs = stmt.executeQuery("SELECT * FROM vols");
                    while (rs.next()) {
                        System.out.println(rs.getInt("id_vol") + " | " + rs.getString("numero_vol") + " | " + rs.getString("ville_depart") + " -> " + rs.getString("ville_arrivee"));
                    }
                    rs.close();
                    stmt.close();
                } else if (choix == 2) {
                    System.out.print("Nom : ");
                    String nom = sc.nextLine();
                    System.out.print("Prenom : ");
                    String prenom = sc.nextLine();
                    System.out.print("Email : ");
                    String email = sc.nextLine();
                    System.out.print("Numero passeport : ");
                    String passeport = sc.nextLine();

                    String sql = "INSERT INTO clients (nom, prenom, email, numero_passeport) VALUES (?, ?, ?, ?)";
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.setString(1, nom);
                    pstmt.setString(2, prenom);
                    pstmt.setString(3, email);
                    pstmt.setString(4, passeport);
                    int lignes = pstmt.executeUpdate();
                    System.out.println("Client ajoute (" + lignes + " ligne)");
                    pstmt.close();
                } else if (choix == 3) {
                    System.out.print("ID du vol : ");
                    int idVol = sc.nextInt();
                    System.out.print("ID du passager : ");
                    int idPassager = sc.nextInt();
                    sc.nextLine();

                    String sql = "INSERT INTO reservations (id_vol, id_passager, date_reservation, statut) VALUES (?, ?, NOW(), ?)";
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.setInt(1, idVol);
                    pstmt.setInt(2, idPassager);
                    pstmt.setString(3, "Confirmée");
                    int lignes = pstmt.executeUpdate();
                    System.out.println("Reservation ajoutee (" + lignes + " ligne)");
                    pstmt.close();
                } else if (choix == 4) {
                    Statement stmt = conn.createStatement();
                    ResultSet rs = stmt.executeQuery("SELECT * FROM reservations");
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
                } else if (choix == 5) {
                    System.out.print("ID de la reservation a annuler : ");
                    int idRes = sc.nextInt();
                    sc.nextLine();

                    String sql = "DELETE FROM reservations WHERE id_reservation = ?";
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.setInt(1, idRes);
                    int lignes = pstmt.executeUpdate();
                    if (lignes > 0) {
                        System.out.println("Reservation annulee (" + lignes + " ligne supprimee)");
                    } else {
                        System.out.println("Aucune reservation trouvee.");
                    }
                    pstmt.close();
                } else if (choix == 0) {
                    System.out.println("Fermeture de l'application.");
                } else {
                    System.out.println("Choix invalide.");
                }

                conn.close();
            } catch (Exception e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }

        sc.close();
    }
}

import javax.swing.SwingUtilities;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            System.out.println("konek");

        } catch (SQLException e) {
            System.out.println("not konek");
            System.out.println(e.getMessage());
        }
    }
}
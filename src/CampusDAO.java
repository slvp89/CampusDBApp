import java.sql.*;

public class CampusDAO {

    public void insertRecord(String name, String department) {
        String sql = "INSERT INTO records(name, department) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, department);
            ps.executeUpdate();
            System.out.println("Record inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void displayRecords() {
        String sql = "SELECT * FROM records";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nID | Name | Department");
            System.out.println("---------------------");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("department")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteRecord(int id) {
        String sql = "DELETE FROM records WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Record deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class CustomerDAO {


    public int insertCustomer(String name, String number, String address) {
        int generatedId = -1;
        try {

            Connection conn = DBConnection.getConnection();
            String query = "INSERT INTO Customers(name,number,address) VALUES(?,?,?)";
            PreparedStatement ps = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, name);
            ps.setString(2, number);
            ps.setString(3, address);

            int rows = ps.executeUpdate();
            System.out.println(rows + "row(s)inserted");

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                generatedId = rs.getInt(1);
            }


        } catch (SQLException e) {
            e.printStackTrace();

        }
        return generatedId;
    }


    public customer getCustomerbyId(int id) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM Customers WHERE customer_id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                customer Customer = new customer(
                        rs.getInt("customer_id"),
                        rs.getString("name"),
                        rs.getString("number"),
                        rs.getString("address")
                );
                return Customer;
            }
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<customer> getallCustomer() {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM Customers";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            List<customer> customers = new ArrayList<>();
            while (rs.next()) {
                customer Customer = new customer(
                        rs.getInt("customer_id"),
                        rs.getString("name"),
                        rs.getString("number"),
                        rs.getString("address")
                );
                customers.add(Customer);
            }
            return customers;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void updateCustomer(int id, String name, String number, String address) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = " UPDATE Customers SET name =?, number =?,address =?  WHERE customer_id =? ";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, number);
            ps.setString(3, address);
            ps.setInt(4, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + "row(s) updated");


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteCustomer(int id) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "DELETE FROM Customers WHERE Customer_id =?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + "row(s) deleted");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class MilkRecordDAO {


    public void insertMilkRecord(int customerid, double morningquantity, double eveningquantity, String date) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "INSERT INTO MilkRecords(customer_id,morningquantity,eveningquantity,date) VALUES(?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, customerid);
            ps.setDouble(2, morningquantity);
            ps.setDouble(3, eveningquantity);
            ps.setString(4, date);

            int rows = ps.executeUpdate();
            System.out.println(rows + "row(s)inserted");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getAllMilkRecords(int customerId) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM MilkRecords WHERE customer_id =?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, customerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                milkrecord record = new milkrecord(
                        rs.getInt("customer_id"),
                        rs.getDouble("morningquantity"),
                        rs.getDouble("eveningquantity"),
                        rs.getString("date").toString()
                );
                record.calculateinfo();
                record.displayinfo();
            }
        } catch (SQLException | InvalidMilkQuantityException e) {
            e.printStackTrace();
        }

    }
    public List <milkrecord> getMilkRecordByCustomerId(int customerId, int month, int year) {
        List<milkrecord>  records = new ArrayList<>();
        try{
            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM MilkRecords WHERE customer_id= ? AND MONTH(date)=? AND YEAR(date)=?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, customerId);
            ps.setInt(2, month);
            ps.setInt(3, year);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                milkrecord record = new milkrecord(
                        rs.getInt("customer_id"),
                        rs.getDouble("morningquantity"),
                        rs.getDouble("eveningquantity"),
                        rs.getString("date")
                );
                records.add(record);
            }
        }catch(SQLException  | InvalidMilkQuantityException e) {
            e.printStackTrace();

        }
        return records;
    }
}
import java.sql.*;
import java.util.List;
import java.util.ArrayList;
public class BillDAO {

        public int insertBill(Bill bill) {

            String query = "INSERT INTO Billrecords " +
                    "(customer_id, milk_rate, total_milk, total_amount, amount_paid, balance, bill_date) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(
                         query, Statement.RETURN_GENERATED_KEYS)) {

                ps.setInt(1, bill.getcustomerid());
                ps.setDouble(2, bill.getmilkrate());
                ps.setDouble(3, bill.getTotallitres());
                ps.setDouble(4, bill.getTotalamount());
                ps.setDouble(5, bill.getamountpaid());
                ps.setDouble(6, bill.getBalance());
                ps.setDate(7, java.sql.Date.valueOf(bill.getdate()));

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

            return -1;
        }
        public List<Bill> getAllBillRecords(){
            List<Bill> records = new ArrayList<>();
            try{
                Connection conn = DBConnection.getConnection();
                String query = "SELECT * FROM Billrecords";
                PreparedStatement ps = conn.prepareStatement(query);

                ResultSet rs = ps.executeQuery();
                while(rs.next()) {
                    Bill record = new Bill(
                           rs.getInt("bill_id"),
                           rs.getInt("customer_id"),
                           rs.getDouble("milk_rate"),
                           rs.getDouble("total_milk"),
                           rs.getDouble("total_amount"),
                           rs.getDouble("amount_paid"),
                           rs.getDouble("balance"),
                           rs.getString("bill_date")
                    );
                    records.add(record);
                }

            }catch (SQLException e){
                e.printStackTrace();

            }
            return records;
        }
    }




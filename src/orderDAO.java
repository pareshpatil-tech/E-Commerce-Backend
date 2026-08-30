import java.sql.*;
import java.util.*;

public class orderDAO {
    // ADD
    public void addCart(orders order) {
        String sql = "INSERT INTO orders (user_id, product_id, quantity, total_price, order_date) VALUES (?,?,?,?, ?)";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);) {
            ps.setInt(1, order.getUser_ID());
            ps.setInt(2, order.getProductID());
            ps.setInt(3, order.getQuantity());
            ps.setInt(4, order.getTotal_price());
            ps.setObject(5, order.getOrder_date());

            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error in connecting to Database: " + e.getMessage());
        }
    }

    // view all
    List<orders> getallOrders() {
        List<orders> list = new ArrayList<>();
        String sql2 = "SELECT * FROM orders";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql2);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new orders(
                        rs.getInt("Order_id"),
                        rs.getInt("User_id"),
                        rs.getInt("Product_id"),
                        rs.getInt("Quantity"),
                        rs.getInt("total_price"),
                        rs.getDate("Order_date").toLocalDate()));

            }
        } catch (SQLException e) {
            System.out.println("Error connecting to database: " + e.getMessage());
        }
        return list;
    }

    // update
    public orders updateOrders(orders order, int order_id) {
        String sql4 = "UPDATE orders SET user_id =?, product_id = ?, quantity=?,total_price=?,order_date= ? where order_id = ?";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql4);) {
            ps.setInt(1, order.getUser_ID());
            ps.setInt(2, order.getProductID());
            ps.setInt(3, order.getQuantity());
            ps.setInt(4, order.getTotal_price());
            ps.setObject(5, order.getOrder_date());
            ps.setInt(6, order_id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Database Connection Failed: " + e.getMessage());
        }
        return order;
    }

    // delete
    public orders deleteOrders(int id) {
        String sql5 = "DELETE FROM orders where order_id = ?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql5);

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Database Connection Failed: " + e.getMessage());
        }
        return null;
    }

}

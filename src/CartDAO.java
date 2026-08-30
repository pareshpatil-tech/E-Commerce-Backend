import java.sql.*;
import java.util.*;

public class CartDAO {
    // ADD cart
    public void addCart(cart cart) {
        String sql = "insert into cart (user_id, product_id, quantity) values (?,?,?)";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);) {
            ps.setInt(1, cart.getUser_ID());
            ps.setInt(2, cart.getProduct_id());
            ps.setInt(3, cart.getQuantity());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Database Connection Failed: " + e.getMessage());
        }
    }

    // Search ALL
    List<cart> getallcart() {
        List<cart> list = new ArrayList<>();
        String sql2 = "select * from cart";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql2);
                ResultSet rs = ps.executeQuery();) {

            while (rs.next()) {
                list.add(new cart(rs.getInt("cart_id"),
                        rs.getInt("User_id"),
                        rs.getInt("Product_id"),
                        rs.getInt("Quantity")));
            }

        } catch (SQLException e) {
            System.out.println("Database Connection Failed : " + e.getMessage());
        }
        return list;
    }

    // SEARCH ONE
    public cart searchbyid(int id) {
        String sql3 = "select * from cart where cart_id =?";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql3);) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new cart(
                            rs.getInt("Cart_id"),
                            rs.getInt("User_id"),
                            rs.getInt("Product_id"),
                            rs.getInt("Quantity"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Database Connection Failed: " + e.getMessage());
        }
        return null;
    }

    // update
    public void updatecart(cart cart, int cart_id) {
        String sql4 = "UPDATE cart SET  product_id =?, quantity=? where cart_id =?";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql4);) {

            ps.setInt(1, cart.getProduct_id());
            ps.setInt(2, cart.getQuantity());
            ps.setInt(3, cart_id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Database Connection Failed : " + e.getMessage());
        }
    }

    // DELETE
    public void deletebyid(int id) {
        String sql5 = "DELETE FROM cart where id = ?";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql5);) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }

    }

}

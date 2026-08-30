import java.sql.*;
import java.util.*;

public class ProductDAO {
    public void addProduct(product product) {
        String sql = "INSERT INTO product (product_name, product_price, quantity) VALUES (?,?,?)";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);) {
            ps.setString(1, product.getProductname());
            ps.setDouble(2, product.getProductprice());
            ps.setInt(3, product.getQuantity());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Databsse connection failed : " + e.getMessage());
        }
    }

    public List<product> getallproducts() {
        List<product> list = new ArrayList<>();
        String sql2 = "SELECT * FROM product";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql2);
                ResultSet rs = ps.executeQuery();) {
            while (rs.next()) {
                list.add(new product(rs.getInt("product_id"),
                        rs.getString("Product_name"),
                        rs.getInt("Product_price"),
                        rs.getInt("Quantity")));
            }
        } catch (SQLException e) {
            System.out.println("Database Connection failed : " + e.getMessage());
        }
        return list;

    }

    public product searchbyid(int id) {
        String sql3 = "SELECT * FROM product where product_id = ?";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql3);) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new product(rs.getInt("product_id"),
                            rs.getString("Product_name"),
                            rs.getInt("Product_price"),
                            rs.getInt("Quantity"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error in connecting database : " + e.getMessage());
        }
        return null;
    }

    public product updateProduct(product product, int product_id) {
        String sql4 = "UPDATE product SET product_name =?, product_price =?, quantity =? where product_id = ?";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql4);) {
            ps.setString(1, product.getProductname());
            ps.setInt(2, product.getProductprice());
            ps.setInt(3, product.getQuantity());
            ps.setInt(4, product_id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }
        return product;
    }

    public product deleteproduct(int id) {
        String sql5 = "DELETE FROM product where product_id = ?";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql5);) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Database Connection Failed: " + e.getMessage());
        }
        return null;
    }
}

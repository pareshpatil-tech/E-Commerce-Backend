import java.sql.*;
import java.util.*;

public class userDAO {
    // add
    public void addUser(user user) {
        String sql = "INSERT INTO users (username, gender ,email) VALUES (?,?,?)";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getGender());
            ps.setString(3, user.getEmail());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error Connecting to database : " + e.getMessage());
            e.printStackTrace();
        }
    }

    // view all
    public List<user> getalluserss() {
        List<user> list = new ArrayList<>();
        String sql2 = "SELECT * FROM users";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql2);
                ResultSet rs = ps.executeQuery();) {
            while (rs.next()) {
                list.add(new user(
                        rs.getInt("user_id"),
                        rs.getString("USERNAME"),
                        rs.getString("GENDER"),
                        rs.getString("EMAIL")));
            }
        } catch (SQLException e) {
            System.out.println("Error in connecting to database : " + e.getMessage());
        }
        return list;
    }

    // view one
    public user getsearchbyid(int id) {
        String sql3 = "SELECT * FROM users where user_id = ? ";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql3);

        ) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new user(
                            rs.getInt("user_id"),
                            rs.getString("USERNAME"),
                            rs.getString("Gender"),
                            rs.getString("Email"));

                }
            }

        } catch (SQLException e) {
            System.out.println("Database failed to connect : " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    // update
    public void updateuser(user user, int user_id) {
        String sql4 = "UPDATE users SET username =? , email =? where user_id = ?";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql4);) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getEmail());
            ps.setInt(3, user_id);

            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error in connecting to database : " + e.getMessage());
        }
    }

    // delete
    public void deleteuser(int id) {
        String sql5 = "DELETE FROM users where user_id =?";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql5);) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error in connecting to database : " + e.getMessage());
        }
    }

}

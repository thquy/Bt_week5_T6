package murach.data;

import murach.business.User;
import java.sql.*;

public class UserDB {

    private static final String URL =
            "jdbc:sqlserver://localhost:1434;databaseName=emaillist;encrypt=true;trustServerCertificate=true;";
    private static final String USERNAME = "sa";
    private static final String PASSWORD = "quy123";

    // thêm record mới
    public static int insert(User user) {
        Connection connection = null;
        PreparedStatement ps = null;
        try {
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String query = "INSERT INTO [User] (Email, FirstName, LastName) VALUES (?, ?, ?)";
            ps = connection.prepareStatement(query);
            ps.setString(1, user.getEmail());
            ps.setString(2, user.getFirstName());
            ps.setString(3, user.getLastName());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        } finally {
            close(ps, connection);
        }
    }

    // update record theo email
    public static int update(User user) {
        Connection connection = null;
        PreparedStatement ps = null;
        try {
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String query = "UPDATE [User] SET FirstName=?, LastName=? WHERE Email=?";
            ps = connection.prepareStatement(query);
            ps.setString(1, user.getFirstName());
            ps.setString(2, user.getLastName());
            ps.setString(3, user.getEmail());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        } finally {
            close(ps, connection);
        }
    }

    // delete record theo email
    public static int delete(User user) {
        Connection connection = null;
        PreparedStatement ps = null;
        try {
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String query = "DELETE FROM [User] WHERE Email=?";
            ps = connection.prepareStatement(query);
            ps.setString(1, user.getEmail());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        } finally {
            close(ps, connection);
        }
    }

    // kiểm tra email có tồn tại chưa
    public static boolean emailExists(String email) {
        Connection connection = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String query = "SELECT Email FROM [User] WHERE Email=?";
            ps = connection.prepareStatement(query);
            ps.setString(1, email);
            rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            close(rs, ps, connection);
        }
    }

    // lấy user theo email
    public static User selectUser(String email) {
        Connection connection = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String query = "SELECT * FROM [User] WHERE Email=?";
            ps = connection.prepareStatement(query);
            ps.setString(1, email);
            rs = ps.executeQuery();
            if (rs.next()) {
                User user = new User();
                user.setFirstName(rs.getString("FirstName"));
                user.setLastName(rs.getString("LastName"));
                user.setEmail(rs.getString("Email"));
                return user;
            }
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        } finally {
            close(rs, ps, connection);
        }
    }

    // hàm tiện ích đóng resource
    private static void close(AutoCloseable... resources) {
        for (AutoCloseable r : resources) {
            if (r != null) {
                try { r.close(); } catch (Exception e) {}
            }
        }
    }
}

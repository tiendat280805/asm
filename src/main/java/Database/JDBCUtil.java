package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCUtil {
	public static Connection getConnection() {
	    try {
	        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
	        String url = "jdbc:sqlserver://localhost:1433;databaseName=BidaShop1;"
	                   + "encrypt=true;trustServerCertificate=true";
	        String user = "tiendat";
	        String pass = "123456";
	        return DriverManager.getConnection(url, user, pass);
	    } catch (Exception e) {
	        throw new RuntimeException("❌ Không thể kết nối CSDL", e);
	    }
	}
    
    // Thực thi SELECT
	public static ResultSet executeQuery(String sql, Object... args) {
	    try {
	        Connection conn = getConnection();
	        PreparedStatement stmt = conn.prepareStatement(sql);
	        for (int i = 0; i < args.length; i++) {
	            stmt.setObject(i + 1, args[i]);
	        }
	        return stmt.executeQuery();
	    } catch (Exception e) {
	        throw new RuntimeException("Lỗi truy vấn dữ liệu", e);
	    }
	}

    // Thực thi INSERT, UPDATE, DELETE
    public static int executeUpdate(String sql, Object... args) {
        try (
            Connection conn = getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ) {
            for (int i = 0; i < args.length; i++) {
                stmt.setObject(i + 1, args[i]);
            }
            return stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Lỗi cập nhật dữ liệu", e);
        }
    }
    
    public static void closeConnection(Connection conn, Statement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}  
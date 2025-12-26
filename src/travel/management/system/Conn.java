package travel.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
//import java.sql.SQLException;
import java.sql.Statement;

public class Conn {

    Connection c;
    Statement s;

 public Conn() {
    String jdbcurl = "jdbc:mysql://localhost:3306/tms";
    String username = "root";
    String password = "root";
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        c = DriverManager.getConnection(jdbcurl, username, password);
        s = c.createStatement();
    } catch (Exception e) {
        throw new RuntimeException("DB init failed: " + e.getMessage(), e);
    }
    }
    
}
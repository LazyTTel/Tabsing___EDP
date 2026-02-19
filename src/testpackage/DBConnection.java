package testpackage;

import java.sql.Connection; 
import java.sql.DriverManager; 
import java.sql.SQLException;
public class DBConnection { 
    public static Connection getConnection() {
        String host = "localhost";
        String username = "root";
        String password = "";
        String databaseName = "tabsing_pos_db";
        Connection con = null; 
        try { 
            con = DriverManager.getConnection( "jdbc:mysql://"+host+"/"+ databaseName, username, password ); 
            return con; 
        } catch (SQLException e) { 
            e.printStackTrace();
            System.out.println(e);
        } return null;
    } 
}

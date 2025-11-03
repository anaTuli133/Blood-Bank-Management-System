/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Project;
import java.sql.*;

/**
 *
 * @author HP
 */
public class ConnectionProvider {
    
    public static Connection getCon()
    {
        try{
            System.out.println("connection");
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("connection2");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/bbms","root","12345");
            System.out.println(con);
            return con;
            
        }
        catch(Exception e)
        {
            return null;
        }
    }
    
}

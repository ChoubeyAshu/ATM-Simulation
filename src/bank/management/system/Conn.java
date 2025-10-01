
package bank.management.system;
import java.sql.*;

public class Conn {
    
    private String url = "jdbc:mysql:///bankmanagementsystem";
    private String name = "root";
    private String password = "Ashu2001@";
    
    Connection c;
    Statement s;
    
    public Conn(){
        
        try{
            c =  DriverManager.getConnection(url, name, password);
            s = c.createStatement();
            
        }catch(Exception e){
            System.out.println(e);
        }
    }
    
}

package tools;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Mydb {
    private final String url="jdbc:mysql://localhost:3306/3b5";
    private final String user="root";
    private final String pass="";



    private Connection connection;

    public Mydb() {
        try{
            connection= DriverManager.getConnection(url,user,pass);
            System.out.println("connected");
        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }
    };


}

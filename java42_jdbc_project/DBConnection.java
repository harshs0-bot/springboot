package java42_jdbc_project;
import java.sql.Connection;
import java.sql.DataTruncation;
import java.sql.DriverManager;

public class DBConnection {
    private static final String URL="jdbc:mysql://localhost:3306/java42_jdbc_project";
    private static final String USER="root";
    private static final String PASSWORD="Cr7@skills";

    public static Connection getConnection(){
        Connection conn=null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn=DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to mysql successfully.");
        }catch(Exception e){
            e.printStackTrace();
        }
        return conn;
    }
}

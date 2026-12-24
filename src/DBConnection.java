import java.math.BigDecimal;
import java.sql.*;
import java.text.Bidi;

public class DBConnection
{
    public static Connection getConnection() throws SQLException
    {
        String url="jdbc:postgresql://localhost:5433/expense-tracker";
        String user="postgres";
        String password = System.getenv("DB_PASSWORD");
        Connection con= DriverManager.getConnection(url,user,password);
        return con;
        //these two lines can be combined into one line as
        //return DriverManager.getConnection(url, user, password);
        //but ive kept two lines for understanding
    }



}

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO
{
    public void addExpense(BigDecimal amount, String description, LocalDate date, int category) throws SQLException
    {
        String sql="INSERT INTO expenses (amount,description,expense_date,category_id) VALUES (?,?,?,?)";
        try(Connection con =DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);)
        {
            ps.setBigDecimal(1,amount);
            ps.setString(2,description);
            ps.setDate(3, Date.valueOf(date));
            ps.setInt(4,category);

            ps.executeUpdate();
        }
    }


    public List<Expense> getAllExpenses() throws SQLException
    {
        String sql="SELECT e.id,e.amount,e.description,e.expense_date,c.name " +
                "FROM expenses  e " +
                "JOIN categories c " +
                "ON e.category_id=c.id";
        List<Expense> list=new ArrayList<>();
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery())
        {

            while(rs.next())
            {
                BigDecimal amount=rs.getBigDecimal("amount");
                String description= rs.getString("description");
                String category_name=rs.getString("name");
                LocalDate date= rs.getDate("expense_date").toLocalDate();
                int id=rs.getInt("id");
                list.add(new Expense(id,amount,description,date,category_name));
            }
        }
        return list;
    }

    public void expensePrinter(List<Expense> exp)
    {
        for(int i=0;i<exp.size();i++)
        {
            Expense e=exp.get(i);
            System.out.println("id->"+e.getId()+" Amount->"+e.getAmount()+" Description->"+e.getDescription()+" Date->"+e.getDate()+" Category name->"+e.getCategory());
        }
    }

    public Boolean deleteExpense(int id)
    {
        String sql="DELETE FROM expenses WHERE id=?";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);)
        {
            ps.setInt(1,id);
            int rows=ps.executeUpdate();
            return rows>0;
        }
        catch(Exception e)
        {
            System.out.println("Error in delete Expense function"+e);
        }
        return false;
    }
}

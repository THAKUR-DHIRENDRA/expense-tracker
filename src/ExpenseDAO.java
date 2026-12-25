import java.math.BigDecimal;
import java.sql.*;
import java.text.Bidi;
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



    public void categoryPrinter(List<Categories> cat)
    {
        //enhanced for loop version
        //can also be applied to above function
        for( Categories c:cat)
        {
            System.out.println("id->"+c.getId()+" Name->"+c.getName());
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


    public List<Categories> getAllCategories() throws SQLException
    {
        String sql="SELECT id,name " +
                "FROM categories " +
                "ORDER BY id";
        List<Categories> list=new ArrayList<>();

        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);)
        {
            ResultSet rs=ps.executeQuery();
            while(rs.next())
            {
               int id=rs.getInt("id");
               String name=rs.getString("name");

                list.add(new Categories(id,name));
            }
        }
        return list;
    }



    public void addCategory(String name) throws SQLException
    {
        String sql="INSERT INTO categories (name) VALUES (?)";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);)
        {
            ps.setString(1,name);
            ps.executeUpdate();
        }
    }



    public boolean updateExpense(BigDecimal amount,String description,LocalDate date,Integer category_id,int id) throws SQLException
    {
        String sql="UPDATE expenses SET amount=COALESCE(?,amount)," +
                "description=COALESCE(?,description)," +
                "expense_date=COALESCE(?,expense_date)," +
                "category_id=COALESCE(?,category_id) " +
                "WHERE id=?";
        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);)
        {

            ps.setInt(5,id);

            if(amount==null)
                ps.setNull(1, Types.NUMERIC);
            else
                ps.setBigDecimal(1,amount);

            ps.setString(2,description);

            if(date==null)
                ps.setNull(3,Types.DATE);
            else
                ps.setDate(3, Date.valueOf(date));

            if(category_id==null)
                ps.setNull(4, Types.INTEGER);
            else
                ps.setInt(4,category_id);


            int result=ps.executeUpdate();
            return result>0;
        }
        catch(SQLException e)
        {
            System.out.println("Error in updating expenses "+e);
        }
        return false;
    }


    public List<Expense> getExpensesByCategory(int category_id) throws SQLException
    {
        String sql="SELECT e.amount,e.description,e.expense_date,c.name " +
                "FROM Expenses e " +
                "JOIN Categories c " +
                "ON e.category_id=c.id " +
                "WHERE e.category_id=?";
        List<Expense> list=new ArrayList<>();

        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);)
        {
            ps.setInt(1,category_id);
            ResultSet rs=ps.executeQuery();


            while(rs.next())
            {
                int id=rs.getInt("id");
                BigDecimal amount=rs.getBigDecimal("amount");
                String description=rs.getString("description");
                String name=rs.getString("name");
                LocalDate date=rs.getDate("expense_date").toLocalDate();
                list.add(new Expense(id,amount,description,date,name));
            }
        }
        return list;
    }




}


import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        ExpenseDAO obj=new ExpenseDAO();
//        try
//        {
//            obj.addExpense(new BigDecimal("600"),"CAP", LocalDate.now(),4);
//            System.out.println("Expense added successfully");
//        }
//        catch (SQLException e)
//        {
//            System.out.println("this is the error "+e);
//        }
        List<Expense> list;
        try
        {
            list=obj.getAllExpenses();
            obj.expensePrinter(list);
        }
        catch(Exception e)
        {
            System.out.println("error in get all expenses method"+e);
        }


    }
}

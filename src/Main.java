
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class Main
{
    public static void main(String[] args)
    {
        ExpenseDAO obj=new ExpenseDAO();



//        try
//        {
//            obj.addExpense(new BigDecimal("2000"),"earbuds", LocalDate.now(),4);
//            System.out.println("Expense added successfully");
//        }
//        catch (SQLException e)
//        {
//            System.out.println("this is the error "+e);
//        }



//        List<Expense> list;
//        try
//        {
//            list=obj.getAllExpenses();
//            obj.expensePrinter(list);
//        }
//        catch(Exception e)
//        {
//            System.out.println("error in get all expenses method"+e);
//        }




//        boolean result=obj.deleteExpense(6);
//        if(result)
//        {
//            System.out.println("Expense deleted successfully");
//        }
//        else
//            System.out.println("Error occurred while deleting expense");



//        try
//        {
//            obj.addCategory("Miscellaneous");
//            List<Categories> lst= obj.getAllCategories();
//            obj.categoryPrinter(lst);
//        }
//        catch (SQLException e)
//        {
//            System.out.println("Error occurred in get all categories section"+e);
//        }



//        try {
//            obj.updateExpense(new BigDecimal("1000"),"JEANS",LocalDate.now(),5,2);
//        }
//        catch (Exception e)
//        {
//            System.out.println("Failed in main method while calling updateexpense funtion "+e);
//        }




        List<Expense> lst;
        try {
            lst=obj.getExpensesByCategory(4);
            obj.expensePrinter(lst);
        }
        catch (SQLException e)
        {
            System.out.println("Error in main funcion of get expenses by categories "+e);
        }


    }
}

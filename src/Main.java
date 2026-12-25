
import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;
import java.util.StringTokenizer;
import java.util.concurrent.ExecutionException;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        ExpenseDAO edao=new ExpenseDAO();
        boolean running =true;

        while(running)
        {
            System.out.println("Expense Tracker menu starts");
            System.out.println("1. Add Expense");
            System.out.println("2. Delete Expense");
            System.out.println("3. Update Expense");
            System.out.println("4. Add Category");
            System.out.println("5. Get All Expenses");
            System.out.println("6. Get All Categories");
            System.out.println("7. Get Expenses By Category");
            System.out.println("8. Exit menu");

            System.out.println("Enter your choice");
            String choice=sc.nextLine();

           try
           {
               switch (choice)
               {
                   case "1":
                   {
                       addExpense(sc,edao);
                       break;

                   }

                   case "2": {
                       deleteExpense(sc, edao);
                       break;
                   }
//
                   case "3":
                   {
                       updateExpense(sc,edao);
                       break;
                   }
//
                   case "4":
                   {
                       addCategory(sc,edao);
                       break;
                   }
//
                   case "5":
                   {
                       getAllExpenses(sc,edao);
                       break;
                   }
//
                   case "6":
                   {
                       getAllCategories(sc,edao);
                       break;
                   }

                   case "7":
                   {
                       getExpensesByCategory(sc,edao);
                       break;
                   }

                   case "8":
                   {
                       running=false;
                       break;
                   }

                   default:
                   {
                       System.out.println("Enter valid choice");
                   }
               }
           }
            catch (NumberFormatException e)
            {
                System.out.println("Enter a valid amount or category id");
            }

           catch(DateTimeParseException e)
            {
                System.out.println("Enter date in YYYY-MM-DD format");
            }
           catch (IllegalArgumentException e)
            {
                System.out.println(e.getMessage());
            }
           catch (SQLException e)
            {
                System.out.println("Database error "+e.getMessage());
            }
        }

        sc.close();
    }



    public static void addExpense(Scanner sc,ExpenseDAO edao) throws SQLException {

        BigDecimal amount=null;
        while(true)
        {
            System.out.println("Enter amount: ");
            String input=sc.nextLine().trim();

            if(input.equalsIgnoreCase("cancel"))
            {
                System.out.println("Operation cancelled, returning to main menu:");
                return;
            }

            if(input.isEmpty())
            {
                System.out.println("Amount cannot be empty,enter positive amount");
                continue;
            }
            try
            {
                BigDecimal value=new BigDecimal(input);
                if(value.signum()<=0) {
                    System.out.println("Amount must be positive");
                    continue;
                }
                amount=value;
                break;
            }
            catch (Exception e) {
                System.out.println("Enter a valid number.");
            }

        }

        String description = null;
        while(true)
        {
            System.out.println("Enter description: ");
            String input=sc.nextLine();
            if(input.equalsIgnoreCase("cancel"))
            {
                System.out.println("Operation cancelled, returning to main menu:");
                return;
            }
            if (input.isEmpty())
            {
                System.out.println("Description can not be empty:");
                continue;
            }
            else
            {
                description=input;
                break;
            }
        }


        LocalDate date=null;
        while(true)
        {
            System.out.println("Enter date in format YYYY-MM-DD :");
            String input=sc.nextLine().trim();
            if(input.equalsIgnoreCase("cancel"))
            {
                System.out.println("Operation cancelled, returning to main menu:");
                return;
            }
            if(input.isEmpty())
            {
                System.out.println("Date cannot be empty:");
                continue;
            }
            try
            {
                date=LocalDate.parse(input);
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Enter the date as YYYY-MM-DD");
            }
        }

        Integer categoryId=null;
        while(true)
        {
            System.out.println("Enter category id: ");
            String input=sc.nextLine().trim();
            if(input.equalsIgnoreCase("cancel"))
            {
                System.out.println("Operation cancelled, returning to main menu:");
                return;
            }
            if(input.isEmpty())
            {
                System.out.println("Category id cannot be empty:");
                continue;
            }
            try {
                categoryId=Integer.parseInt(input);
                if(categoryId<=0)
                {
                    System.out.println("CategoryId must be positive");
                    continue;
                }
                break;
            }
            catch (NumberFormatException e) {
                System.out.println("Enter a valid id");
            }
        }





            edao.addExpense(amount,description,date,categoryId);
            System.out.println("Expenses added successfully ");

    }



    public static void deleteExpense(Scanner sc,ExpenseDAO edao) throws SQLException
    {
        System.out.println("Enter the id no of the expense to be deleted: ");
        String input =sc.nextLine().trim();

        if(input.equalsIgnoreCase("cancel"))
        {
            System.out.println("Operation cancelled, returning to main menu:");
            return;
        }

        int id=Integer.parseInt(input);
        if(id<=0)
            throw new IllegalArgumentException("Id must be positive");

        boolean result=edao.deleteExpense(id);
        if(result)
            System.out.println("Expense with id:"+id+" deleted successfully");
        else
            System.out.println("No expense found with id:"+id+" Enter a valid id");
    }



    public static void updateExpense(Scanner sc,ExpenseDAO edao) throws SQLException {
        System.out.println("Enter ID of the expense to be updated");
        int id=Integer.parseInt(sc.nextLine().trim());


        BigDecimal amount=null;
        while(true)
        {
            System.out.println("Enter new amount,or press Enter to keep old amount");
            String input=sc.nextLine().trim();

            if(input.equalsIgnoreCase("cancel"))
            {
                System.out.println("Operation cancelled, returning to main menu:");
                return;
            }

            if(input.isEmpty())
                break;
            try
            {
                amount=new BigDecimal(input);
                if(amount.signum()<=0)
                    throw new IllegalArgumentException("Amount must be positive: ");
                break;
            }
            catch(IllegalArgumentException e)
            {
                System.out.println(e.getMessage());
            }
        }


        String description=null;
        while(true)
        {
            System.out.println("Enter new Description,or press Enter to keep old description");
            String input=sc.nextLine();

            if(input.equalsIgnoreCase("cancel"))
            {
                System.out.println("Operation cancelled, returning to main menu:");
                return;
            }

            if(input.isEmpty())
                break;

            description=input;
            break;
        }




        LocalDate date=null;
        while(true)
        {
            System.out.println("Enter new Date, or press Enter to keep old date:");
            String input=sc.nextLine().trim();

            if(input.equalsIgnoreCase("cancel"))
            {
                System.out.println("Operation cancelled, returning to main menu:");
                return;
            }

            if(input.isEmpty())
                break;

            try {
                date=LocalDate.parse(input);
                break;
            }
            catch (DateTimeParseException e)
            {
                System.out.println("Invalid date format.Enter the date in YYYY-MM-DD format");
            }

        }



        Integer categoryId=null;
        while(true)
        {
            System.out.println("Enter new category id,or press Enter to keep old category id");
            String input=sc.nextLine().trim();

            if(input.equalsIgnoreCase("cancel"))
            {
                System.out.println("Operation cancelled, returning to main menu:");
                return;
            }

            if(input.isEmpty())
                break;

            try {
                categoryId= Integer.parseInt(input);
                break;
            }
            catch (IllegalArgumentException e)
            {
                System.out.println("categoryId must be positive");
            }
        }






        boolean result=edao.updateExpense(amount,description,date,categoryId,id);
        if(result)
            System.out.println("Expense with id:"+id+" updated successfully");
        else
            System.out.println("NO expense found with id:"+id+" Enter a valid expense id");

    }






    public static void addCategory(Scanner sc,ExpenseDAO edao) throws SQLException {


        while(true)
        {
            System.out.println("Enter name of new category:");
            String input=sc.nextLine().trim();
            if(input.isEmpty())
                System.out.println("Name cannot be blank,enter valid name");
            else if(input.equalsIgnoreCase("cancel"))
            {
                System.out.println("Operation cancelled, returning to main menu");
                return;
            }
            else
            {
                edao.addCategory(input);
                break;
            }
        }
    }




    public static void getAllExpenses(Scanner sc,ExpenseDAO edao) throws SQLException
    {
        try {
            List<Expense> lst=edao.getAllExpenses();
            edao.expensePrinter(lst);
        }
        catch(Exception e)
        {
            System.out.println("Error while printing expenses: "+e.getMessage());
        }
    }



    public static void getAllCategories(Scanner sc,ExpenseDAO edao) throws SQLException
    {
        try {
            List<Categories> lst=edao.getAllCategories();
            edao.categoryPrinter(lst);
        }
        catch (SQLException e)
        {
            System.out.println("Error while printing categories: "+e.getMessage());
        }
    }



    public static void getExpensesByCategory(Scanner sc,ExpenseDAO edao)
    {
        Integer categoryId=null;
        while(true)
        {
            System.out.println("Enter categoryId to get expenses by category: ");
            String input=sc.nextLine().trim();
            if(input.isEmpty())
                System.out.println("category id cannot be empty,enter valid category id");
            else if(input.equalsIgnoreCase("cancel"))
            {
                System.out.println("Operation cancelled, returning to main menu");
                return;
            }
           else
           {
               try
               {
                   categoryId=Integer.parseInt(input);
                   List<Expense>lst= edao.getExpensesByCategory(categoryId);
                   if(lst.isEmpty())
                       System.out.println("NO expenses found with this category id,enter valid category id");
                   else
                   {
                       edao.expensePrinter(lst);
                       break;
                   }

               }
               catch (IllegalArgumentException | SQLException e)
               {
                   System.out.println("Enter valid category id"+e.getMessage());
               }
           }

        }
    }


}

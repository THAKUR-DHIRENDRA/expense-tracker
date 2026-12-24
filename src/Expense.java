import java.math.BigDecimal;
import java.time.LocalDate;

public class Expense
{
    private BigDecimal amount;
    private int id;
    private String description;
    private LocalDate date;
    private String category;

    public Expense(int id,BigDecimal amount,String description,LocalDate date,String category)
    {
        this.id=id;
        this.amount=amount;
        this.description=description;
        this.date=date;
        this.category=category;
    }

    public int getId()
    {
        return id;
    }

    public BigDecimal getAmount()
    {
        return amount;
    }

    public String getDescription()
    {
        return description;
    }

    public String getCategory()
    {
        return category;
    }

    public LocalDate getDate()
    {
        return date;
    }

    @Override
    public String toString()
    {
        String row="id->"+id+" Amount->"+amount+" Description->"+description+" Date->"+date+" Category->"+category;
        return row;
    }

}

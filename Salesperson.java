import java.util.ArrayList;

public class Salesperson extends Person {
    private int salespersonId;
    private int vehicleSold;
    // From associations
    private ArrayList<Invoice> invoices;
}
import java.util.ArrayList;

public class Customer extends Person {
    private int customerId;
    // From associations
    private ArrayList<Invoice> invoices;
}
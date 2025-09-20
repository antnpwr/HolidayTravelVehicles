import java.util.ArrayList;

public class Invoice {
    private int invoiceId;
    private float tax;
    private float licenseFee;
    private float finalNegotiatedPrice;
    // From associations
    private Customer customer;
    private Salesperson salesperson;
    private RecreationalVehicle vehicle;
    private TradeInVehicle tradeInVehicle;
    private ArrayList<DealerInstalledOption> dealerInstalledOption;
}